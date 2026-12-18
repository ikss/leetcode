package easy

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MinimumCostToDivideArrayIntoSubarraysTest {
    @Test
    fun test1() {
        val nums = intArrayOf(3, 1, 4)
        val cost = intArrayOf(4, 6, 6)
        val k = 1
        val expected = 110L

        assertEquals(expected, MinimumCostToDivideArrayIntoSubarrays.minimumCost(nums, cost, k))
    }

    @Test
    fun test2() {
        val nums = intArrayOf(4, 8, 5, 1, 14, 2, 2, 12, 1)
        val cost = intArrayOf(7, 2, 8, 4, 2, 2, 1, 1, 2)
        val k = 7
        val expected = 985L

        assertEquals(expected, MinimumCostToDivideArrayIntoSubarrays.minimumCost(nums, cost, k))
    }
}