package hard

import data_structures.TreeNode

/**
 * Given the root of a binary tree where every node has a unique value and a target integer k,
 * return the value of the nearest leaf node to the target k in the tree.
 *
 * Nearest to a leaf means the least number of edges traveled on the binary tree to reach any leaf of the tree.
 * Also, a node is called a leaf if it has no children.
 *
 * [URL](https://leetcode.com/problems/closest-leaf-in-a-binary-tree/)
 */
object ClosestLeafInABinaryTree {
    private val leafNode = TreeNode(-1)

    fun findClosestLeaf(root: TreeNode?, k: Int): Int {
        root ?: return -1
        val graph = HashMap<TreeNode, ArrayList<TreeNode>>()
        val start = HashSet<TreeNode>()

        traverse(root, k, graph, start)

        val visited = HashSet<TreeNode>()
        val queue = java.util.ArrayDeque<TreeNode>()
        for (s in start) {
            queue.offer(s)
            visited.add(s)
        }

        while (queue.isNotEmpty()) {
            val curr = queue.poll()
            val neighbours = graph[curr]!!
            if (neighbours[0] === leafNode) {
                return curr.`val`
            }

            for (neigh in neighbours) {
                if (!visited.add(neigh)) continue
                queue.offer(neigh)
            }
        }
        return -1
    }

    private fun traverse(node: TreeNode, k: Int, graph: HashMap<TreeNode, ArrayList<TreeNode>>, start: HashSet<TreeNode>) {
        if (node.`val` == k) {
            start.add(node)
        }

        if (node.left == null && node.right == null) {
            graph[node] = arrayListOf(leafNode)
            return
        }

        node.left?.let {
            graph.computeIfAbsent(node) { ArrayList() }.add(it)
            graph.computeIfAbsent(it) { ArrayList() }.add(node)
            traverse(it, k, graph, start)
        }

        node.right?.let {
            graph.computeIfAbsent(node) { ArrayList() }.add(it)
            graph.computeIfAbsent(it) { ArrayList() }.add(node)
            traverse(it, k, graph, start)
        }
    }
}