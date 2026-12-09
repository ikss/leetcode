package medium

/**
 * You are given two strings s and sub. You are also given a 2D character array mappings where
 * `mappings[i] = [oldi, newi]` indicates that you may perform the following operation any number of times:
 *
 * * Replace a character oldi of sub with newi.
 *
 * Each character in sub cannot be replaced more than once.
 *
 * Return true if it is possible to make sub a substring of s by replacing zero or more characters according to mappings.
 * Otherwise, return false.
 *
 * A substring is a contiguous non-empty sequence of characters within a string.
 *
 * [URL](https://leetcode.com/problems/match-substring-after-replacement/)
 */
object MatchSubstringAfterReplacement {
    fun matchReplacement(s: String, sub: String, mappings: Array<CharArray>): Boolean {
        val replacements = HashMap<Char, HashSet<Char>>()
        for ((from, to) in mappings) {
            replacements.computeIfAbsent(from) { HashSet() }.add(to)
        }

        for (start in 0 .. s.length - sub.length) {
            if (similar(s, sub, start, replacements)) {
                return true
            }
        }

        return false
    }

    private fun similar(s: String, sub: String, start: Int, replacements: Map<Char, Set<Char>>): Boolean {
        for (i in sub.indices) {
            if (s[start + i] != sub[i] && s[start + i] !in replacements[sub[i]].orEmpty()) {
                return false
            }
        }
        return true
    }
}
