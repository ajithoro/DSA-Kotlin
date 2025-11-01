package books.elements_of_programming_interviews.binary_tree

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree

fun main() {
    val binaryTree = getBinaryTree(listOf(6, 271, 561, 28, 0, null, 3, *List(6) { null }.toTypedArray(), 17))
    println(binaryTree)
    println(createListOfLeaves(binaryTree))
}

/**
 * Hint:
 * Build the result incrementally, it's easy if the partial result is a global
 *
 * A fairly direct approach is to use two passes, one to compute the leaves, and the other to assign ranks to the leaves,
 * with the left-most leaf getting the lowest rank. The final result is the leaves sorted by ascending order of rank.
 *
 * Improvement:
 * It's not necessary to make two passes, if we process the tree from left to right, the leaves occur in the desired
 * order, so we can incrementally add them to the result.
 *
 * TC: O(n)
 */

fun createListOfLeaves(root: TreeNode?): List<Int> {
    val resultList = mutableListOf<Int>()
    addLeavesFromLeftToRight(root, resultList)

    return resultList
}

fun addLeavesFromLeftToRight(root: TreeNode?, resultList: MutableList<Int>) {
    if (root == null) {
        return
    }
    if (root.left == null && root.right == null) {
        resultList.add(root.`val`)
    } else {
        addLeavesFromLeftToRight(root.left, resultList)
        addLeavesFromLeftToRight(root.right, resultList)
    }
}
