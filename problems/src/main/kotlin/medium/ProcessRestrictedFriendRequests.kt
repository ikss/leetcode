package medium

/**
 * You are given an integer n indicating the number of people in a network. Each person is labeled from 0 to n - 1.
 *
 * You are also given a 0-indexed 2D integer array restrictions, where `restrictions[i] = [xi, yi]` means that person xi
 * and person yi cannot become friends, either directly or indirectly through other people.
 *
 * Initially, no one is friends with each other. You are given a list of friend requests as a 0-indexed 2D integer array
 * requests, where `requests[j] = [uj, vj]` is a friend request between person uj and person vj.
 *
 * A friend request is successful if uj and vj can be friends. Each friend request is processed in the given order
 * (i.e., `requests[j]` occurs before `requests[j + 1]`), and upon a successful request, uj and vj become direct friends
 * for all future friend requests.
 *
 * Return a boolean array result, where each `result[j]` is true if the jth friend request is successful or false if it is not.
 *
 * Note: If uj and vj are already direct friends, the request is still successful.
 *
 * [URL](https://leetcode.com/problems/process-restricted-friend-requests/)
 */
object ProcessRestrictedFriendRequests {
    fun friendRequests(n: Int, restrictions: Array<IntArray>, requests: Array<IntArray>): BooleanArray {
        val uf = UnionFind(n, restrictions)

        return BooleanArray(requests.size) { i ->
            val (f1, f2) = requests[i]

            uf.union(f1, f2)
        }
    }

    private class UnionFind(val size: Int, val restrictions: Array<IntArray>) {
        val parents = IntArray(size) { it }
        val ranks = IntArray(size) { 1 }

        fun find(node: Int): Int {
            var parent = parents[node]

            if (parent != node) {
                parents[node] = find(parent)
            }

            return parents[node]
        }

        fun union(n1: Int, n2: Int): Boolean {
            val p1 = find(n1)
            val p2 = find(n2)

            if (p1 == p2) return true

            for ((r1, r2) in restrictions) {
                val rp1 = find(r1)
                val rp2 = find(r2)

                if (rp1 == p1 && rp2 == p2 || rp1 == p2 && rp2 == p1) return false
            }

            val (parent, child) = if (ranks[p1] >= ranks[p2]) p1 to p2 else p2 to p1

            parents[child] = parent
            ranks[parent] += ranks[child]

            return true
        }
    }
}
