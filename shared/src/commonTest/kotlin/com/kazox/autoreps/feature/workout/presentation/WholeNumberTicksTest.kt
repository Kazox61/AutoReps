package com.kazox.autoreps.feature.workout.presentation

import kotlin.test.Test
import kotlin.test.assertEquals

class WholeNumberTicksTest {
    @Test
    fun endsAtTheFirstTickThatFitsTheValue() {
        assertEquals(listOf(0, 1, 2, 3), wholeNumberTicks(3))
        assertEquals(listOf(0, 30, 60, 90), wholeNumberTicks(61, step = 30))
        assertEquals(listOf(0, 30, 60), wholeNumberTicks(60, step = 30))
    }

    @Test
    fun doublesTheStepInsteadOfPilingUpLabels() {
        assertEquals(listOf(0, 8, 16, 24, 32), wholeNumberTicks(25))
        assertEquals(listOf(0, 120, 240, 360, 480, 600), wholeNumberTicks(600, step = 30))
    }

    @Test
    fun zeroStillHasAnAxis() {
        assertEquals(listOf(0, 30), wholeNumberTicks(0, step = 30))
    }
}
