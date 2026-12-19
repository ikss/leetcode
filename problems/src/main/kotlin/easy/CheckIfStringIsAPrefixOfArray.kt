package easy

import data_structures.TreeNode
import java.util.*

/**
 * Given a string s and an array of strings words, determine whether s is a prefix string of words.
 *
 * A string s is a prefix string of words if s can be made by concatenating the first k strings in words for some
 * positive k no larger than words.length.
 *
 * Return true if s is a prefix string of words, or false otherwise.
 *
 * [URL](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/)
 */
object CheckIfStringIsAPrefixOfArray {
    fun isPrefixString(s: String, words: Array<String>): Boolean {
        var currIndex = 0
        var currIndexInWord = 0
        var currWord = 0

        for (i in s.indices) {
            if (currWord == words.size || s[currIndex] != words[currWord][currIndexInWord]) {
                return false
            }
            currIndex++
            currIndexInWord++
            if (currIndexInWord == words[currWord].length) {
                currWord++
                currIndexInWord = 0
            }
        }

        return currIndexInWord == 0
    }
}
