package books.elements_of_programming_interviews.binary_tree

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree
import kotlin.math.abs
import kotlin.math.max

fun main() {
    val balancedBinaryTree = getBinaryTree(listOf(1, 2, 3, 4,5, 6,7, 8, 9, 10, 11, 12, 13, null, null, 16, 17))
    val notBalancedBinaryTree = getBinaryTree(listOf(1, 2, 3, 4,5, null, null, 8, 9, 10, 11, null, null, null, null, 16, 17))
    println(isHeightBalanced(balancedBinaryTree))
    println(isHeightBalanced(notBalancedBinaryTree))
}

/**
 * TC: O(n)
 * SC: O(h)
 */

class BalancedStatusWithHeight(val node: TreeNode?, val isBalanced: Boolean, val height: Int)

fun isHeightBalanced(root: TreeNode?): Boolean {
    return checkIfBalanced(root).isBalanced
}

fun checkIfBalanced(root: TreeNode?): BalancedStatusWithHeight {
    if (root == null) {
        return BalancedStatusWithHeight(root, true, -1)
    }
    val leftSubtreeResult = checkIfBalanced(root.left)
    if (!leftSubtreeResult.isBalanced) {
        return leftSubtreeResult
    }

    val rightSubtreeResult = checkIfBalanced(root.right)
    if (!rightSubtreeResult.isBalanced) {
        return rightSubtreeResult
    }

    val height = max(leftSubtreeResult.height, rightSubtreeResult.height) + 1
    val isBalanced = abs(leftSubtreeResult.height - rightSubtreeResult.height) <= 1

    return BalancedStatusWithHeight(root, isBalanced, height)
}
