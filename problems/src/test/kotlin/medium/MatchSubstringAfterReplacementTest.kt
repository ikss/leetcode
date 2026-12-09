package medium

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MatchSubstringAfterReplacementTest {
    @Test
    fun test1() {
        val s = "fool3e7bar"
        val sub = "leet"
        val mappings = arrayOf(charArrayOf('e', '3'), charArrayOf('t', '7'), charArrayOf('t', '8'))
        val expected = true

        assertEquals(expected, MatchSubstringAfterReplacement.matchReplacement(s, sub, mappings))
    }

    @Test
    fun test2() {
        val s = "fooleetbar"
        val sub = "f00l"
        val mappings = arrayOf(charArrayOf('o', '0'))
        val expected = false

        assertEquals(expected, MatchSubstringAfterReplacement.matchReplacement(s, sub, mappings))
    }

    @Test
    fun test3() {
        val s = "Fool33tbaR"
        val sub = "leetd"
        val mappings = arrayOf(
            charArrayOf('e', '3'),
            charArrayOf('t', '7'),
            charArrayOf('t', '8'),
            charArrayOf('d', 'b'),
            charArrayOf('p', 'b'),
        )
        val expected = true

        assertEquals(expected, MatchSubstringAfterReplacement.matchReplacement(s, sub, mappings))
    }
}