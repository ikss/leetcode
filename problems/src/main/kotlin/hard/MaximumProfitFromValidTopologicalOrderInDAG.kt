package hard

/**
 * You are given a Directed Acyclic Graph (DAG) with n nodes labeled from 0 to n - 1, represented by a 2D array edges,
 * where `edges[i] = [ui, vi]` indicates a directed edge from node ui to vi. Each node has an associated score given in an
 * array score, where `score[i]` represents the score of node i.
 *
 * You must process the nodes in a valid topological order.
 * Each node is assigned a 1-based position in the processing order.
 *
 * The profit is calculated by summing up the product of each node's score and its position in the ordering.
 *
 * Return the maximum possible profit achievable with an optimal topological order.
 *
 * A topological order of a DAG is a linear ordering of its nodes such that for every directed edge u → v,
 * node u comes before v in the ordering.
 *
 * [URL](https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/)
 */
object MaximumProfitFromValidTopologicalOrderInDAG {

    fun maxProfit(n: Int, edges: Array<IntArray>, score: IntArray): Int {
        val pre = IntArray(n)
        for (e in edges) {
            pre[e[1]] = pre[e[1]] or (1 shl e[0])
        }

        val f = IntArray(1 shl n) { -1 }
        f[0] = 0
        for (s in 0..<(1 shl n)) {
            if (f[s] == -1) {
                continue
            }
            val pos = Integer.bitCount(s) + 1
            for (v in 0..<n) {
                if (((s shr v) and 1) == 1 || (s and pre[v]) != pre[v]) {
                    continue
                }
                val t = s or (1 shl v)
                f[t] = maxOf(f[t], f[s] + pos * score[v])
            }
        }
        return f[(1 shl n) - 1]
    }
}