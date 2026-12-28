package medium

import java.util.*

/**
 * You are given an integer array lights of length n, representing positions 0 through n - 1 on a road.
 *
 * For each position i:
 * * If `lights[i] = v`, where v > 0, there is a working bulb at position i that illuminates every position from
 * max(0, i - v) to min(n - 1, i + v), inclusive.
 * * If `lights[i] = 0`, there is no working bulb at position i.
 *
 * A position is visible if it is illuminated by at least one working bulb.
 *
 * You may install additional bulbs at any positions. Each additional bulb installed at position j illuminates
 * positions from max(0, j - 1) to min(n - 1, j + 1), inclusive.
 *
 * Return the minimum number of additional bulbs required to make every position on the road visible.
 *
 * [URL](https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/)
 */
object MinimumLightsToIlluminateARoad {
    fun minLights(lights: IntArray): Int {
        val n = lights.size
        val state = IntArray(n + 1)

        for (i in lights.indices) {
            val v = lights[i]
            if (v == 0) continue

            state[maxOf(0, i - v)]++
            state[minOf(n, i + v + 1)]--
        }

        var additional = 0

        var running = 0
        for (i in lights.indices) {
            running += state[i]

            if (running == 0) {
                additional++
                running++
                state[minOf(n, i + 3)]--
            }
        }
        return additional
    }
}
