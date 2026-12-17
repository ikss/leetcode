package easy

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class LongestArithmeticSequenceAfterChangingAtMostOneElementTest {
    @Test
    fun test1() {
        val nums = intArrayOf(9, 7, 5, 10, 1)
        val expected = 5

        assertEquals(expected, LongestArithmeticSequenceAfterChangingAtMostOneElement.longestArithmetic(nums))
    }

    @Test
    fun test2() {
        val nums = intArrayOf(1, 2, 6, 7)
        val expected = 3

        assertEquals(expected, LongestArithmeticSequenceAfterChangingAtMostOneElement.longestArithmetic(nums))
    }
}