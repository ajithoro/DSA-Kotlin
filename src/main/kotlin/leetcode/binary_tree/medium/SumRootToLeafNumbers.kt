package leetcode.binary_tree.medium

import common.binary_tree.TreeNode

fun main() {

}

/**
 * Recursive
 */
private fun sumNumbers(root: TreeNode?): Int {
    return sumNumbersHelper(root, 0)
}

private fun sumNumbersHelper(root: TreeNode?, partialSum: Int): Int {
    if (root == null) {
        return 0
    }

    val sum = partialSum * 10 + root.`val`
    if (root.left == null && root.right == null) {
        return sum
    }

    val leftSubtreeSum = sumNumbersHelper(root.left, sum)
    val rightSubtreeSum = sumNumbersHelper(root.right, sum)

    return leftSubtreeSum + rightSubtreeSum
}
