package easy

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class SecondLargestDigitInAStringTest {
    @Test
    fun test1() {
        val s = "dfa12321afd"
        val expected = 2

        assertEquals(expected, SecondLargestDigitInAString.secondHighest(s))
    }

    @Test
    fun test2() {
        val s = "abc1111"
        val expected = -1

        assertEquals(expected, SecondLargestDigitInAString.secondHighest(s))
    }
}