package medium

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class UglyNumberIIITest {
    @Test
    fun test1() {
        val n = 3
        val a = 2
        val b = 3
        val c = 5
        val expected = 4

        assertEquals(expected, UglyNumberIII.nthUglyNumber(n, a, b, c))
    }

    @Test
    fun test2() {
        val n = 4
        val a = 2
        val b = 3
        val c = 4
        val expected = 6

        assertEquals(expected, UglyNumberIII.nthUglyNumber(n, a, b, c))
    }
}