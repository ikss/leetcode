package easy

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ToggleLightBulbsTest {
    @Test
    fun test1() {
        val bulbs = listOf(10, 30, 20, 10)
        val expected = listOf(20, 30)

        assertEquals(expected, ToggleLightBulbs.toggleLightBulbs(bulbs))
    }

    @Test
    fun test2() {
        val bulbs = listOf(100, 100)
        val expected = listOf<Int>()

        assertEquals(expected, ToggleLightBulbs.toggleLightBulbs(bulbs))
    }
}