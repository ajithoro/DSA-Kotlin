package org.horo.leetcode.binary_tree.easy

import org.horo.common.binary_tree.TreeNode
import org.horo.common.binary_tree.getBinaryTree

fun main() {
    println(isSameTree(getBinaryTree(listOf(1, 2, 3)), getBinaryTree(listOf(1, 2, 3))))
    println(isSameTree(getBinaryTree(listOf(1, 2)), getBinaryTree(listOf(1, null, 2))))
    println(isSameTree(getBinaryTree(listOf(1, 2, 1)), getBinaryTree(listOf(1, 1, 2))))
}

/**
 * Recursion
 * Time Complexity: O(n)
 * Space Complexity: O(h) h: height of the tree
 */

fun isSameTree(p: TreeNode?, q: TreeNode?): Boolean {
    if (p == null && q == null) {
        return true
    } else if (p != null && q != null) {
        return (p.`val` == q.`val`) && isSameTree(p.left, q.left) && isSameTree(p.right, q.right)
    }
    return false
}
