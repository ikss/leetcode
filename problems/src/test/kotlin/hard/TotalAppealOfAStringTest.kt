package hard

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class TotalAppealOfAStringTest {
    @Test
    fun test1Naive() {
        val s = "abbca"
        val expected = 28L

        assertEquals(expected, TotalAppealOfAString.appealSumNaive(s))
    }

    @Test
    fun test2Naive() {
        val s = "code"
        val expected = 20L

        assertEquals(expected, TotalAppealOfAString.appealSumNaive(s))
    }

    @Test
    fun test1Optimized() {
        val s = "abbca"
        val expected = 28L

        assertEquals(expected, TotalAppealOfAString.appealSumOptimized(s))
    }

    @Test
    fun test2Optimized() {
        val s = "code"
        val expected = 20L

        assertEquals(expected, TotalAppealOfAString.appealSumOptimized(s))
    }
}