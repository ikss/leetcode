package medium

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MinimumLightsToIlluminateARoadTest {
    @Test
    fun test1() {
        val lights = intArrayOf(0, 0, 0, 0)
        val expected = 2

        assertEquals(expected, MinimumLightsToIlluminateARoad.minLights(lights))
    }

    @Test
    fun test2() {
        val lights = intArrayOf(0, 0, 0, 2, 0)
        val expected = 1

        assertEquals(expected, MinimumLightsToIlluminateARoad.minLights(lights))
    }
}