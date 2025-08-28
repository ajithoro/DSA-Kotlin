package leetcode.binary_tree.easy

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree
import kotlin.math.max

fun main() {
    val binaryTree = getBinaryTree(listOf(3, 9, 20, null, null, 15, 7))
    binaryTree.toString()
    println(maxDepth(binaryTree))
}

/**
 * Recursion
 * Time Complexity: O(n)
 * Space Complexity: O(h) h: height of the tree
 */

fun maxDepth(root: TreeNode?): Int {
    if (root == null) {
        return 0
    }

    return max(maxDepth(root.left), maxDepth(root.right)) + 1
}
