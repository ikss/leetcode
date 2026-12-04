package easy

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class FirstMatchingCharacterFromBothEndsTest {
    @Test
    fun test1() {
        val s = "abcacbd"
        val expected = 1

        assertEquals(expected, FirstMatchingCharacterFromBothEnds.firstMatchingIndex(s))
    }

    @Test
    fun test2() {
        val s = "abc"
        val expected = 1

        assertEquals(expected, FirstMatchingCharacterFromBothEnds.firstMatchingIndex(s))
    }

    @Test
    fun test3() {
        val s = "abcdab"
        val expected = -1

        assertEquals(expected, FirstMatchingCharacterFromBothEnds.firstMatchingIndex(s))
    }
}