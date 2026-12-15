package hard

import data_structures.TreeBuilder
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ClosestLeafInABinaryTreeTest {
    @Test
    fun test1() {
        val tree = TreeBuilder.build(1, 3, 2)
        val k = 1
        val expected = 3

        assertEquals(expected, ClosestLeafInABinaryTree.findClosestLeaf(tree, k))
    }

    @Test
    fun test2() {
        val tree = TreeBuilder.build(1)
        val k = 1
        val expected = 1

        assertEquals(expected, ClosestLeafInABinaryTree.findClosestLeaf(tree, k))
    }
}