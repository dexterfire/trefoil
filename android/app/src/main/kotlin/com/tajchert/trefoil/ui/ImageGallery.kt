/* Image gallery adapted from OpenCode Mobile (opencode-mobile/opencode-mobile).
 * Images are decoded downsampled bitmaps supplied by the caller; this file owns only presentation.
 */
package com.tajchert.trefoil.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.tajchert.trefoil.R
import com.tajchert.trefoil.ui.adaptive.TfIconButton
import kotlinx.coroutines.launch

/** One decoded image in a timeline gallery: [bitmap] is already downsampled by [com.tajchert.trefoil.downloads.InlineImageLoader]. */
internal data class TimelineImage(val name: String, val bitmap: android.graphics.Bitmap) {
    val image: ImageBitmap by lazy { bitmap.asImageBitmap() }
}

/**
 * A 2-column tiled gallery for a message's images, like OpenCode Mobile's gallery. A tap opens the pager at that tile.
 */
@Composable
internal fun TimelineImageGrid(images: List<TimelineImage>, modifier: Modifier = Modifier) {
    if (images.isEmpty()) return
    var selected by remember { mutableIntStateOf(-1) }
    val shape = RoundedCornerShape(12.dp)
    Column(modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        images.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                row.forEach { image ->
                    val index = images.indexOf(image)
                    Box(Modifier.weight(1f).aspectRatio(1f).clip(shape).background(Tf.colors.s1)
                        .clickable { selected = index }) {
                        Image(image.image, image.name, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                    }
                }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
    if (selected >= 0) FullScreenImagePager(images, selected) { selected = -1 }
}

/** Full-screen pager with pinch zoom and drag-to-dismiss (OpenCode Mobile viewer behaviour). */
@Composable
private fun FullScreenImagePager(images: List<TimelineImage>, initial: Int, onClose: () -> Unit) {
    Dialog(onDismissRequest = onClose, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        val pager = rememberPagerState(initialPage = initial, pageCount = { images.size })
        val scope = rememberCoroutineScope()
        Box(Modifier.fillMaxSize().background(Color.Black)) {
            HorizontalPager(state = pager, modifier = Modifier.fillMaxSize()) { page ->
                ZoomableImage(images[page].image, images[page].name)
            }
            Row(Modifier.align(Alignment.TopCenter).padding(12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("${pager.currentPage + 1} / ${images.size}", color = Color.White)
            }
            Row(Modifier.align(Alignment.BottomCenter).padding(16.dp), horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                TfIconButton(TfIcons.Back, stringResource(R.string.image_previous), { scope.launch { pager.animateScrollToPage((pager.currentPage - 1).coerceAtLeast(0)) } }, tint = Color.White)
                TfIconButton(TfIcons.Close, stringResource(R.string.close), onClose, tint = Color.White)
                TfIconButton(TfIcons.ChevronRight, stringResource(R.string.image_next), { scope.launch { pager.animateScrollToPage((pager.currentPage + 1).coerceAtMost(images.lastIndex)) } }, tint = Color.White)
            }
        }
    }
}

@Composable
private fun ZoomableImage(image: ImageBitmap, name: String) {
    var scale by remember { mutableFloatStateOf(1f) }
    var x by remember { mutableFloatStateOf(0f) }
    var y by remember { mutableFloatStateOf(0f) }
    val animated by animateFloatAsState(scale, label = "image-scale")
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Image(image, name, Modifier.fillMaxSize()
            .pointerInput(Unit) {
                detectTransformGestures { _, pan, zoom, _ ->
                    scale = (scale * zoom).coerceIn(1f, 5f)
                    if (scale == 1f) { x = 0f; y = 0f } else { x += pan.x; y += pan.y }
                }
                detectTapGestures(onDoubleTap = { scale = if (scale > 1f) 1f else 2.5f; if (scale == 1f) { x = 0f; y = 0f } })
            }
            .graphicsLayer(scaleX = animated, scaleY = animated, translationX = x, translationY = y),
            contentScale = ContentScale.Fit)
    }
}
