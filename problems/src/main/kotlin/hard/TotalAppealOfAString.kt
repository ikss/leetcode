package hard

import java.util.*

/**
 * The appeal of a string is the number of distinct characters found in the string.
 *
 * * For example, the appeal of "abbca" is 3 because it has 3 distinct characters: 'a', 'b', and 'c'.
 *
 * Given a string s, return the total appeal of all of its substrings.
 *
 * A substring is a contiguous sequence of characters within a string.
 *
 * [URL](https://leetcode.com/problems/total-appeal-of-a-string/)
 */
object TotalAppealOfAString {
    fun appealSumNaive(s: String): Long {
        var result = s.length.toLong()

        val counts = IntArray(26)
        for (l in 2 .. s.length) {
            result += calculateAppeal(s, l, counts)
            Arrays.fill(counts, 0)
        }

        return result
    }

    private fun calculateAppeal(s: String, l: Int, counts: IntArray): Long {
        var diffChars = 0

        var end = 0
        while (end < l) {
            val i = s[end++] - 'a'
            if (++counts[i] == 1) {
                diffChars++
            }
        }

        var result = diffChars.toLong()

        while (end < s.length) {
            if (--counts[s[end - l] - 'a'] == 0) {
                diffChars--
            }
            if (++counts[s[end] - 'a'] == 1) {
                diffChars++
            }
            end++
            result += diffChars
        }

        return result
    }

    fun appealSumOptimized(s: String): Long {
        val last = IntArray(26) { -1 }
        val n = s.length
        var result = 0L
        for (i in 0..<n) {
            val c = s[i] - 'a'
            result += (i - last[c]).toLong() * (n - i)
            last[c] = i
        }
        return result
    }
}
