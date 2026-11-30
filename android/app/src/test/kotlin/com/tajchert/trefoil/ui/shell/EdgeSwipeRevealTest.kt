package com.tajchert.trefoil.ui.shell

import androidx.activity.ComponentActivity
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.swipeRight
import com.tajchert.trefoil.core.model.ClientState
import com.tajchert.trefoil.core.model.ConnectionStatus
import com.tajchert.trefoil.core.model.Project
import com.tajchert.trefoil.core.model.SavedEnvironment
import com.tajchert.trefoil.core.model.ThreadSummary
import com.tajchert.trefoil.ui.ShellStart
import com.tajchert.trefoil.ui.TrefoilApp
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/**
 * The start-edge swipe of a phone conversation: it is the gesture twin of the Back that reveals the thread list, so it
 * must bring the list back, and a vertical drag that starts on the same edge must stay the conversation's own scroll.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], qualifiers = "w411dp-h891dp")
class EdgeSwipeRevealTest {
    @get:Rule val compose = createAndroidComposeRule<ComponentActivity>()
    private val environment = SavedEnvironment("fixture", "Fixture", "https://fixture.invalid", "fixture")
    private val fixture = ClientState(environment = environment, connection = ConnectionStatus.Connected,
        projects = listOf(Project("p", "Project")), threads = listOf(ThreadSummary("t", "p", "Fixture thread")))
    private val projectHeader = compose.onNodeWithContentDescription("Проект Project")

    private fun setApp(state: ClientState = fixture, start: ShellStart = ShellStart()) = compose.setContent {
        TrefoilApp(state, listOf(environment), { _, _, _ -> }, {}, {}, {}, {}, { _, _, _ -> }, null, {}, {}, {}, {}, {}, {}, {}, start = start)
    }

    /** A thread is open on a phone: the list is off screen, and only Back or this swipe brings it back. */
    private fun openConversation() = setApp(fixture.copy(selectedThreadId = "t"), ShellStart(showThread = true))

    @Test fun aStartEdgeSwipeBringsTheThreadListBack() {
        openConversation()
        compose.onNodeWithText("Fixture thread").assertExists()
        projectHeader.assertDoesNotExist()

        compose.onRoot().performTouchInput { swipeRight(startX = 2f, endX = width * .7f, durationMillis = 220) }
        compose.waitForIdle()

        projectHeader.assertExists()
    }

    @Test fun aVerticalDragFromTheEdgeStaysTheConversationsScroll() {
        openConversation()

        compose.onRoot().performTouchInput {
            down(Offset(4f, height * .8f))
            moveTo(Offset(6f, height * .5f))
            moveTo(Offset(8f, height * .2f))
            up()
        }
        compose.waitForIdle()

        projectHeader.assertDoesNotExist()
    }

    @Test fun aSwipeThatStartsAwayFromTheEdgeIsIgnored() {
        openConversation()

        compose.onRoot().performTouchInput { swipeRight(startX = width * .4f, endX = width * .95f, durationMillis = 220) }
        compose.waitForIdle()

        projectHeader.assertDoesNotExist()
    }
}
