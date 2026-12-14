package easy

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ReplaceAllDigitsWithCharactersTest {
    @Test
    fun test1() {
        val s = "a1c1e1"
        val expected = "abcdef"

        assertEquals(expected, ReplaceAllDigitsWithCharacters.replaceDigits(s))
    }

    @Test
    fun test2() {
        val s = "a1b2c3d4e"
        val expected = "abbdcfdhe"

        assertEquals(expected, ReplaceAllDigitsWithCharacters.replaceDigits(s))
    }
}