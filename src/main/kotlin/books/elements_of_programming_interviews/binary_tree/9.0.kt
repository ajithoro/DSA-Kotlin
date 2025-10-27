package books.elements_of_programming_interviews.binary_tree

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree

fun main() {
    val binaryTree = getBinaryTree(List(17) { it + 1 })
    println(binaryTree)
    println(binaryTreeTraversal(binaryTree, TraversalType.PreOrder).joinToString("->"))
    println(binaryTreeTraversal(binaryTree, TraversalType.InOrder).joinToString("->"))
    println(binaryTreeTraversal(binaryTree, TraversalType.PostOrder).joinToString("->"))
}

/**
 * TC: O(n)
 * SC: O(h) min of h = log n (complete binary tree) and max of h = n (skewed tree)
 */
fun binaryTreeTraversal(root: TreeNode?, traversalType: TraversalType): List<Int> {
    val resultList = mutableListOf<Int>()
    binaryTreeTraversalHelper(root, traversalType, resultList)
    return resultList
}

fun binaryTreeTraversalHelper(root: TreeNode?, traversalType: TraversalType, resultList: MutableList<Int>) {
    if (root == null) {
        return
    }
    if (traversalType == TraversalType.PreOrder) {
        resultList.add(root.`val`)
    }
    binaryTreeTraversalHelper(root.left, traversalType, resultList)

    if (traversalType == TraversalType.InOrder) {
        resultList.add(root.`val`)
    }

    binaryTreeTraversalHelper(root.right, traversalType, resultList)

    if (traversalType == TraversalType.PostOrder) {
        resultList.add(root.`val`)
    }
}

enum class TraversalType {
    InOrder,
    PreOrder,
    PostOrder
}
