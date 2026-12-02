package medium

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class SmallestStringWithSwapsTest {
    @Test
    fun test1() {
        val s = "dcab"
        val pairs = listOf(listOf(0, 3), listOf(1, 2))
        val expected = "bacd"

        assertEquals(expected, SmallestStringWithSwaps.smallestStringWithSwaps(s, pairs))
    }

    @Test
    fun test2() {
        val s = "dcab"
        val pairs = listOf(listOf(0, 3), listOf(1, 2), listOf(0, 2))
        val expected = "abcd"

        assertEquals(expected, SmallestStringWithSwaps.smallestStringWithSwaps(s, pairs))
    }

    @Test
    fun test3() {
        val s = "cba"
        val pairs = listOf(listOf(0, 1), listOf(1, 2))
        val expected = "abc"

        assertEquals(expected, SmallestStringWithSwaps.smallestStringWithSwaps(s, pairs))
    }
}