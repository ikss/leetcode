package hard

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class TotalAppealOfAStringTest {
    @Test
    fun test1() {
        val s = "abbca"
        val expected = 28L

        assertEquals(expected, TotalAppealOfAString.appealSum(s))
    }

    @Test
    fun test2() {
        val s = "code"
        val expected = 20L

        assertEquals(expected, TotalAppealOfAString.appealSum(s))
    }
}