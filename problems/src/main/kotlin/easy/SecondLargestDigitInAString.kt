package easy

/**
 * Given an alphanumeric string s, return the second largest numerical digit that appears in s,
 * or -1 if it does not exist.
 *
 * An alphanumeric string is a string consisting of lowercase English letters and digits.
 *
 * [URL](https://leetcode.com/problems/second-largest-digit-in-a-string/)
 */
object SecondLargestDigitInAString {
    fun secondHighest(s: String): Int {
        var max = -1
        var max2 = -1

        for (c in s) {
            if (c !in '0'..'9') continue

            val digit = c - '0'
            if (digit == max) continue

            if (digit > max) {
                max2 = max
                max = digit
            } else if (digit > max2) {
                max2 = digit
            }
        }

        return max2
    }
}