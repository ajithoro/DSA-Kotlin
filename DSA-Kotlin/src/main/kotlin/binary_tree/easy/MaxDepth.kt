package binary_tree.easy

import kotlin.math.max

/**
 * 104. Maximum Depth of Binary Tree
 * https://leetcode.com/problems/maximum-depth-of-binary-tree/description/
 */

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
