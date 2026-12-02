package medium

import java.util.TreeMap

/**
 * You are given a string s, and an array of pairs of indices in the string pairs where `pairs[i] = [a, b]`
 * indicates 2 indices(0-indexed) of the string.
 *
 * You can swap the characters at any pair of indices in the given pairs any number of times.
 *
 * Return the lexicographically smallest string that s can be changed to after using the swaps.
 *
 * [URL](https://leetcode.com/problems/smallest-string-with-swaps/)
 */
object SmallestStringWithSwaps {
    fun smallestStringWithSwaps(s: String, pairs: List<List<Int>>): String {
        val uf = UnionFind(s)

        for ((from, to) in pairs) {
            uf.union(from, to)
        }
        val result = StringBuilder(s.length)

        for (i in s.indices) {
            result.append(uf.pickNext(i))
        }

        return result.toString()
    }

    private class UnionFind(val s: String) {
        val n = s.length
        val parents = IntArray(n) { it }
        val ranks = IntArray(n) { 1 }
        val maps = Array(n) {
            val map = TreeMap<Char, Int>()
            map[s[it]] = 1
            map
        }

        fun find(num: Int): Int {
            val parent = parents[num]

            if (num != parent) {
                parents[num] = find(parent)
            }
            return parents[num]
        }

        fun union(num1: Int, num2: Int) {
            val parent1 = find(num1)
            val parent2 = find(num2)

            if (parent1 == parent2) return

            val (parent, child) = if (ranks[parent1] >= ranks[parent2]) parent1 to parent2 else parent2 to parent1

            val newMap = maps[parent]
            for ((k, v) in maps[child]) {
                newMap[k] = newMap.getOrDefault(k, 0) + v
            }
            maps[child].clear()
            parents[child] = parent
            ranks[parent] += ranks[child]
        }

        fun pickNext(num: Int): Char {
            val map = maps[find(num)]

            val e = map.firstEntry()
            val newValue = e.value - 1
            if (newValue == 0) {
                map.remove(e.key)
            } else {
                map[e.key] = newValue
            }

            return e.key
        }
    }
}
