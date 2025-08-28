package org.horo.leetcode.binary_tree.easy

import org.horo.common.binary_tree.TreeNode
import org.horo.common.binary_tree.getBinaryTree
import kotlin.math.max

fun main() {
    println(maxDepth(getBinaryTree(listOf(3, 9, 20, null, null, 15, 7))))
    println(maxDepth(getBinaryTree(listOf(1, null, 2))))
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
