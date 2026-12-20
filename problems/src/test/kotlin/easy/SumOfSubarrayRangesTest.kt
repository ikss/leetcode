package easy

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class SumOfSubarrayRangesTest {
    @Test
    fun test1() {
        val nums = intArrayOf(1, 2, 3)
        val expected = 4L

        assertEquals(expected, SumOfSubarrayRanges.subArrayRanges(nums))
    }

    @Test
    fun test2() {
        val nums = intArrayOf(1, 3, 3)
        val expected = 4L

        assertEquals(expected, SumOfSubarrayRanges.subArrayRanges(nums))
    }

    @Test
    fun test3() {
        val nums = intArrayOf(4, -2, -3, 4, 1)
        val expected = 59L

        assertEquals(expected, SumOfSubarrayRanges.subArrayRanges(nums))
    }
}