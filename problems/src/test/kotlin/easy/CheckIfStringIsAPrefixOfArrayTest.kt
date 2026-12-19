package easy

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class CheckIfStringIsAPrefixOfArrayTest {
    @Test
    fun test1() {
        val s = "iloveleetcode"
        val words = arrayOf("i", "love", "leetcode", "apples")
        val expected = true

        assertEquals(expected, CheckIfStringIsAPrefixOfArray.isPrefixString(s, words))
    }

    @Test
    fun test2() {
        val s = "iloveleetcode"
        val words = arrayOf("apples", "i", "love", "leetcode")
        val expected = false

        assertEquals(expected, CheckIfStringIsAPrefixOfArray.isPrefixString(s, words))
    }
}