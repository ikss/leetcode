package hard

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MaximumProfitFromValidTopologicalOrderInDAGTest {
    @Test
    fun test1() {
        val n = 2
        val edges = arrayOf(intArrayOf(0, 1))
        val score = intArrayOf(2, 3)
        val expected = 8

        assertEquals(expected, MaximumProfitFromValidTopologicalOrderInDAG.maxProfit(n, edges, score))
    }

    @Test
    fun test2() {
        val n = 3
        val edges = arrayOf(intArrayOf(0, 1), intArrayOf(0, 2))
        val score = intArrayOf(1, 6, 3)
        val expected = 25

        assertEquals(expected, MaximumProfitFromValidTopologicalOrderInDAG.maxProfit(n, edges, score))
    }
}