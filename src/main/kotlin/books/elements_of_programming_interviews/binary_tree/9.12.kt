package books.elements_of_programming_interviews.binary_tree

import common.binary_tree.TreeNode

fun main() {
    println(reconstructPreorder(listOf(6, 271, 28, null, null, 0, null, null, 561, null, 3, 17, null, null, null)))
}

/**
 * Assumption:
 * The preorder traversal computation is modified to mark where a left or right child is empty. (null = empty children)
 *
 * Hint:
 * It's difficult to solve this problem by examining the preorder traversal visit sequence from left-to-right
 *
 * Brute force:
 * Brute force approach is to enumerate all binary trees and compare the resulting preorder sequence with the given one.
 * This approach will have unacceptable time complexity.
 *
 * Improvement:
 * First node in the sequence is the root, and the sequence for the root's left subtree appears before all the nodes in
 * the root's right subtree. It is not easy to see where the left subtree sequence ends. However, if we solve the
 * problem recursively, we can assume that the routine correctly computes the left subtree, which will also tell us
 * where the right subtree begins.
 *
 * TC: O(n)
 */

private var subtreeIndex: Int = 0

fun reconstructPreorder(preorder: List<Int?>): TreeNode? {
    if (preorder.isEmpty()) {
        return null
    }
    subtreeIndex = 0

    return reconstructPreorderSubtree(preorder)
}

fun reconstructPreorderSubtree(preorder: List<Int?>): TreeNode? {
    val subtreeKey = preorder[subtreeIndex]
    subtreeIndex++
    if (subtreeKey == null) {
        return null
    }

    val leftSubtree = reconstructPreorderSubtree(preorder)
    val rightSubtree = reconstructPreorderSubtree(preorder)

    return TreeNode(subtreeKey, leftSubtree, rightSubtree)
}
