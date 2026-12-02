package com.tajchert.trefoil.core.session

import com.tajchert.trefoil.core.protocol.string
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import org.junit.Assert.assertEquals
import org.junit.Test

class RevertCheckpointTest {
    private fun projection(json: String) = Json.parseToJsonElement(json).jsonObject

    private val base = """
        {"messages":[{"id":"m","runId":"r2"}],
         "runs":[{"id":"r1","ordinal":1},{"id":"r2","ordinal":2},{"id":"r3","ordinal":3}],
         "checkpointScopes":[
           {"id":"root-1","kind":"root_run"},
           {"id":"sub-1","kind":"subagent"},
           {"id":"tool-1","kind":"tool"}],
         "checkpoints":[
           {"id":"c0","scopeId":"root-1","appRunOrdinal":0,"status":"ready"},
           {"id":"c1","scopeId":"root-1","appRunOrdinal":1,"status":"ready"},
           {"id":"c1b","scopeId":"root-1","appRunOrdinal":1,"status":"missing"},
           {"id":"sub","scopeId":"sub-1","appRunOrdinal":1,"status":"ready"},
           {"id":"tool","scopeId":"tool-1","appRunOrdinal":1,"status":"ready"}]}
    """.trimIndent()

    @Test fun revertsToTheCheckpointBeforeTheMessagesRun() {
        val selected = selectRevertCheckpoint(projection(base), "m", restoreFiles = true)
        // Greatest ordinal < 2 among ready root_run checkpoints, excluding subagent/tool scopes.
        assertEquals("c1", selected["id"].toString().trim('"'))
    }

    @Test fun withoutFileRestoreMissingCheckpointsAreAccepted() {
        val noReadyAtOne = base.replace(""""id":"c1","scopeId":"root-1","appRunOrdinal":1,"status":"ready"""", """"id":"c1","scopeId":"root-1","appRunOrdinal":1,"status":"missing"""")
        val selected = selectRevertCheckpoint(projection(noReadyAtOne), "m", restoreFiles = false)
        assertEquals("c1", selected["id"].toString().trim('"'))
    }

    @Test fun withFileRestoreMissingCheckpointsAreRejected() {
        val noReadyAtOne = base.replace(""""id":"c1","scopeId":"root-1","appRunOrdinal":1,"status":"ready"""", """"id":"c1","scopeId":"root-1","appRunOrdinal":1,"status":"missing"""")
        val selected = selectRevertCheckpoint(projection(noReadyAtOne), "m", restoreFiles = true)
        // Falls back to ordinal 0, since c1 is missing and cannot restore files.
        assertEquals("c0", selected["id"].toString().trim('"'))
    }

    @Test fun oldServersWithoutScopesDoNotFilterEverythingOut() {
        val json = """
            {"messages":[{"id":"m","runId":"r2"}],
             "runs":[{"id":"r2","ordinal":2}],
             "checkpoints":[{"id":"legacy","scopeId":"legacy-root","appRunOrdinal":1,"status":"ready"}]}
        """.trimIndent()
        assertEquals("legacy", selectRevertCheckpoint(projection(json), "m", restoreFiles = true)["id"].toString().trim('"'))
    }
}
