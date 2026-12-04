package easy

/**
 * You are given a string s of length n consisting of lowercase English letters.
 *
 * Return the smallest index i such that `s[i] == s[n - i - 1]`.
 *
 * If no such index exists, return -1.
 *
 * [URL](https://leetcode.com/problems/first-matching-character-from-both-ends/)
 */
object FirstMatchingCharacterFromBothEnds {
    fun firstMatchingIndex(s: String): Int {
        val n = s.length
        for (i in 0..n / 2) {
            if (s[i] == s[n - i - 1]) {
                return i
            }
        }
        return -1
    }
}