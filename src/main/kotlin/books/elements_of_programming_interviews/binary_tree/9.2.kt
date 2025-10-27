package books.elements_of_programming_interviews.binary_tree

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree

fun main() {
    val symmetricBinaryTree = getBinaryTree(
        listOf(
            314,
            6,
            6,
            null,
            2,
            2,
            null,
            *List(3) { null }.toTypedArray(),
            3,
            3
        )
    )
    val notSymmetricBinaryTree0 = getBinaryTree(
        listOf(
            314,
            6,
            6,
            null,
            2,
            2,
            null,
            *List(3) { null }.toTypedArray(),
            3,
            1,
        )
    )
    val notSymmetricBinaryTree1 = getBinaryTree(
        listOf(
            314,
            6,
            6,
            null,
            2,
            2,
            null,
            *List(3) { null }.toTypedArray(),
            3
        )
    )
    println(symmetricBinaryTree)
    println(notSymmetricBinaryTree0)
    println(notSymmetricBinaryTree1)
    println(isSymmetric(symmetricBinaryTree))
    println(isSymmetric(notSymmetricBinaryTree0))
    println(isSymmetric(notSymmetricBinaryTree1))
}

/**
 * TC: O(n)
 * SC: O(h)
 */
fun isSymmetric(root: TreeNode?): Boolean {
    return if (root == null) true else checkSymmetric(root.left, root.right)
}

fun checkSymmetric(leftSubtree: TreeNode?, rightSubtree: TreeNode?): Boolean {
    if (leftSubtree == null && rightSubtree == null) {
        return true
    }
    if (leftSubtree == null || rightSubtree == null) {
        return false
    }

    return leftSubtree.`val` == rightSubtree.`val` && checkSymmetric(leftSubtree.left, rightSubtree.right)
            && checkSymmetric(leftSubtree.right, rightSubtree.left)
}
