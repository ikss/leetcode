package hard

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class CountFertilePyramidsInALandTest {
    @Test
    fun test1() {
        val grid = arrayOf(intArrayOf(0, 1, 1, 0), intArrayOf(1, 1, 1, 1))
        val expected = 2

        assertEquals(expected, CountFertilePyramidsInALand.countPyramids(grid))
    }

    @Test
    fun test2() {
        val grid = arrayOf(intArrayOf(1, 1, 1), intArrayOf(1, 1, 1))
        val expected = 2

        assertEquals(expected, CountFertilePyramidsInALand.countPyramids(grid))
    }

    @Test
    fun test3() {
        val grid = arrayOf(
            intArrayOf(1, 1, 1, 1, 0),
            intArrayOf(1, 1, 1, 1, 1),
            intArrayOf(1, 1, 1, 1, 1),
            intArrayOf(0, 1, 0, 0, 1),
        )
        val expected = 13

        assertEquals(expected, CountFertilePyramidsInALand.countPyramids(grid))
    }
}