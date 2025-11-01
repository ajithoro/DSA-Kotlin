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
 * Full Binary Tree:
 * A full binary tree is a binary tree in which every node other than the leaves has two children.
 *
 * Perfect binary tree:
 * A perfect binary tree is a full binary tree in which all leaves are at the same depth, and in which every parent has
 * two children.
 *
 * Complete binary tree:
 * A complete binary tree is a binary tree in which every level, except possibly the last, is completely filled, and all
 * nodes are as far left as possible.
 * (This terminology is not universal, e.g., some authors use complete binary tree where we write perfect tree)
 *
 * The number of non-leaf nodes in a full binary tree is one less than the number of leaves.
 *
 * A perfect binary tree of height h contains exactly 2^(h+1) - 1 nodes, of which 2^h are leaves.
 *
 * A complete binary tree on n nodes has height [log n].
 *
 * If tree traversal is implemented recursively then
 * TC: O(n)
 * SC: O(h) where h is the maximum depth of the function call stack
 * if each node has a parent field, the traversal can be done with O(1) additional space complexity.
 */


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
