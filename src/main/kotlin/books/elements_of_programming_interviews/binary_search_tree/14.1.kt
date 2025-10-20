package books.elements_of_programming_interviews.binary_search_tree

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree

fun main() {
    println(isBinaryTreeBST(getBinaryTree(listOf(4, 2, 5, 1, 3, null, 6))))
    println(isBinaryTreeBST(getBinaryTree(listOf(4, 2, 5, 1, 3, 6, 6))))
}

/**
 * TC: O(n)
 * SC: O(h)
 */

fun isBinaryTreeBST(root: TreeNode?): Boolean {
    return isKeysInRange(root, Int.MIN_VALUE, Int.MAX_VALUE)
}

private fun isKeysInRange(root: TreeNode?, lowerBound: Int, upperBound: Int): Boolean {
    if (root == null) {
        return true
    } else if (root.`val` !in lowerBound..upperBound) {
        return false
    }

    return isKeysInRange(root.left, lowerBound, root.`val`)
            && isKeysInRange(root.right, root.`val`, upperBound)
}
