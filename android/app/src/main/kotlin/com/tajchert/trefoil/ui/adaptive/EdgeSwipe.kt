package com.tajchert.trefoil.ui.adaptive

import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.changedToUpIgnoreConsumed
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.unit.dp
import kotlin.math.abs

/** How far from the start edge a swipe may begin: the width the platform reserves for its own back gesture. */
private val EdgeSwipeStart = 20.dp

/** How far the finger must travel towards the end edge before the swipe counts, so a stray nudge does nothing. */
private val EdgeSwipeDistance = 72.dp

/**
 * A swipe to the right that starts on the start edge and runs [onReveal], the gesture twin of the Back handling that
 * reveals a hidden thread list. Composed only where [enabled]: a phone's conversation, or a wide window whose list is
 * collapsed.
 *
 * The pointer is observed on the initial pass and consumed only once the drag is horizontal, so the content keeps its
 * own taps and vertical scrolling: a drag that clears the touch slop downwards first is that scroll, not this gesture.
 */
internal fun Modifier.edgeSwipeToReveal(enabled: Boolean, onReveal: () -> Unit): Modifier =
    if (!enabled) this else this.pointerInput(onReveal) {
        val edge = EdgeSwipeStart.toPx()
        val distance = EdgeSwipeDistance.toPx()
        val slop = viewConfiguration.touchSlop
        awaitEachGesture {
            val down = awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)
            if (down.position.x > edge) return@awaitEachGesture
            var travelled = 0f
            var revealing = false
            while (true) {
                val event = awaitPointerEvent(PointerEventPass.Initial)
                val change = event.changes.firstOrNull { it.id == down.id } ?: break
                val delta = change.positionChange()
                travelled += delta.x
                if (revealing) change.consume()
                if (!revealing) {
                    // The content's own vertical scroll wins the gesture when it clears the slop first.
                    if (abs(delta.y) > slop && abs(delta.y) > abs(travelled)) break
                    if (travelled > slop) revealing = true
                } else if (travelled >= distance) {
                    onReveal()
                    break
                }
                if (change.changedToUpIgnoreConsumed()) break
            }
        }
    }
