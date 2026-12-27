package easy

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class TrafficSignalColorTest {
    @Test
    fun test1() {
        val timer = 60
        val expected = "Red"

        assertEquals(expected, TrafficSignalColor.trafficSignal(timer))
    }

    @Test
    fun test2() {
        val timer = 5
        val expected = "Invalid"

        assertEquals(expected, TrafficSignalColor.trafficSignal(timer))
    }

    @Test
    fun test3() {
        val timer = 0
        val expected = "Green"

        assertEquals(expected, TrafficSignalColor.trafficSignal(timer))
    }
}