package leetcode.binary_tree.easy

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree

fun main() {
    val root = getBinaryTree(listOf(1, 1))
    val subRoot = getBinaryTree(listOf(1))
    println(root)
    println(subRoot)
    println(isSubtree(root, subRoot))
}

/**
 * Note: tree can have multiple equal keys
 * TC: O(n)
 * SC: O(h)
 */
fun isSubtree(root: TreeNode?, subRoot: TreeNode?): Boolean {
    if (root == null && subRoot == null) {
        return true
    }
    if (root == null || subRoot == null) {
        return false
    }

    return if (root.`val` == subRoot.`val`) {
        return if (isSameTree(root, subRoot)) {
            true
        } else {
            isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot)
        }
    } else {
        isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot)
    }
}

private fun isSameTree(tree0: TreeNode?, tree1: TreeNode?): Boolean {
    if (tree0 == null && tree1 == null) {
        return true
    }
    if (tree0 == null || tree1 == null) {
        return false
    }

    return (tree0.`val` == tree1.`val`)
            && isSameTree(tree0.left, tree1.left)
            && isSameTree(tree0.right, tree1.right)
}
