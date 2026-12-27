package easy

/**
 * You are given an integer timer representing the remaining time (in seconds) on a traffic signal.
 *
 * The signal follows these rules:
 * * If timer == 0, the signal is "Green"
 * * If timer == 30, the signal is "Orange"
 * * If 30 < timer <= 90, the signal is "Red"
 *
 * Return the current state of the signal. If none of the above conditions are met, return "Invalid".
 *
 * [URL](https://leetcode.com/problems/traffic-signal-color/)
 */
object TrafficSignalColor {
    fun trafficSignal(timer: Int): String {
        return when (timer) {
            0 -> "Green"
            30 -> "Orange"
            in 30..90 -> "Red"
            else -> "Invalid"
        }
    }
}
