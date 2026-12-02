/* Signed-attachment upload adapted from T3 Code contracts/assets.ts (MIT).
 * Copyright (c) 2026 T3 Tools Inc. See licenses/T3-Code-MIT.txt.
 */
package com.tajchert.trefoil.core.session

import com.tajchert.trefoil.core.model.SavedEnvironment
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.Authenticator
import okhttp3.CookieJar
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import okio.BufferedSink
import java.io.InputStream
import java.util.concurrent.TimeUnit

/**
 * POSTs attachment bytes to a server-signed URL. No cookies, bearer credentials or redirects are used:
 * the signed token in the path is the only credential, as in [SignedFileDownloader].
 */
internal class SignedAttachmentUploader(http: OkHttpClient) {
    private val http = http.newBuilder().followRedirects(false).followSslRedirects(false)
        .authenticator(Authenticator.NONE).cookieJar(CookieJar.NO_COOKIES).build()

    suspend fun upload(
        environment: SavedEnvironment,
        relativeUrl: String,
        mimeType: String,
        sizeBytes: Long,
        bytes: () -> InputStream,
        isCurrent: () -> Boolean,
    ) = withContext(Dispatchers.IO) {
        val base = validatedEnvironmentUrl(environment.baseUrl, environment.allowInsecureHttp)
        val parsed = runCatching { java.net.URI(relativeUrl) }.getOrNull()
        check(parsed != null && !parsed.isAbsolute && parsed.rawAuthority == null && parsed.rawQuery == null && parsed.rawFragment == null &&
            relativeUrl.length <= 4096 && Regex("^/api/attachments/upload/[A-Za-z0-9_.-]+$").matches(relativeUrl)) { "Server returned an invalid upload address" }
        val target = base.resolve(relativeUrl) ?: error("Server returned an invalid upload address")
        check(target.encodedPath == relativeUrl && target.pathSegments.size == 4 && target.pathSegments[2] == "upload" &&
            target.pathSegments.last().none { it == '/' || it == '\\' || it.isISOControl() } && target.pathSegments.last() !in setOf(".", "..")) { "Server returned an invalid upload address" }
        validatedEnvironmentUrl(target.toString(), environment.allowInsecureHttp)
        check(isCurrent()) { "Connection or selected thread changed; upload cancelled" }
        check(Regex("^[A-Za-z0-9!#\$&^_.+-]+/[A-Za-z0-9!#\$&^_.+-]+$").matches(mimeType)) { "Invalid attachment type" }
        val mediaType = mimeType.toMediaType()
        val body = object : RequestBody() {
            override fun contentType() = mediaType
            override fun contentLength() = sizeBytes
            override fun writeTo(sink: BufferedSink) {
                bytes().use { input ->
                    val buffer = ByteArray(32 * 1024)
                    var total = 0L
                    while (true) {
                        val count = input.read(buffer)
                        if (count == -1) break
                        check(total + count <= sizeBytes && total + count <= MAX_BYTES) { "Attachment is larger than declared" }
                        sink.write(buffer, 0, count)
                        total += count
                    }
                    check(total == sizeBytes) { "Attachment size did not match the declaration" }
                }
            }
        }
        val call = http.newCall(Request.Builder().url(target).post(body).build())
        call.timeout().timeout(10, TimeUnit.MINUTES)
        val cancellation = launch(Dispatchers.Unconfined, start = CoroutineStart.UNDISPATCHED) {
            try { awaitCancellation() } finally { call.cancel() }
        }
        try {
            currentCoroutineContext().ensureActive()
            call.execute().use { response ->
                check(response.isSuccessful) { if (response.code in setOf(401, 403)) "Upload access expired or was denied; try again" else "Upload failed (HTTP ${response.code})" }
            }
            check(isCurrent()) { "Connection or selected thread changed; upload cancelled" }
        } catch (error: CancellationException) { throw error }
        catch (error: IllegalStateException) { throw error }
        catch (_: Exception) { currentCoroutineContext().ensureActive(); throw IllegalStateException("Upload failed. Check the connection and try again.") }
        finally { cancellation.cancel() }
    }

    companion object { const val MAX_BYTES = 50L * 1024 * 1024 }
}
