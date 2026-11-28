package org.myfastingapp.app

import org.junit.Assert.assertEquals
import org.junit.Test
import org.myfastingapp.app.domain.FastingPhases

class FastingPhaseTest {
    private val hour = 3_600_000L

    @Test
    fun extendedPhaseBeforeLongerTargetDoesNotClaimTargetPassed() {
        val phase = FastingPhases.forElapsed(elapsedMillis = 25 * hour, targetMillis = 36 * hour)

        assertEquals("Extended fast", phase.title)
        assertEquals("Over a day in.", phase.body)
    }

    @Test
    fun extendedPhaseAfterTargetSaysTargetPassed() {
        val phase = FastingPhases.forElapsed(elapsedMillis = 25 * hour, targetMillis = 24 * hour)

        assertEquals("Extended fast", phase.title)
        assertEquals("Past your target.", phase.body)
    }

    @Test
    fun extendedPhaseExactlyAtTargetSaysTargetPassed() {
        val phase = FastingPhases.forElapsed(elapsedMillis = 30 * hour, targetMillis = 30 * hour)

        assertEquals("Past your target.", phase.body)
    }
}
