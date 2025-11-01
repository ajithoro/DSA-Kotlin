package books.elements_of_programming_interviews.binary_tree

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree

fun main() {
    val binaryTree = getBinaryTree(listOf(6, 271, 561, 28, 0, null, 3, *List(6) { null }.toTypedArray(), 17))
    println(binaryTree)
    println(exteriorBinaryTree(binaryTree))
    println(exteriorBinaryTree(binaryTree).map { it.`val` })
}

/**
 * Notes:
 * The exterior of a binary tree is the following sequence of nodes, the nodes from the root to the left-most node,
 * followed by the leaves in the left-to-right order, followed by the nodes from the rightmost node to the root. By
 * leftmost node, we mean the leaf in the left subtree of the root that appears first in an inorder traversal. If the
 * root does not have left subtree, the root itself is the leftmost node. The rightmost node is defined similarly.
 *
 * Hint:
 * Handle the root's left child and right child in mirror fashion.
 *
 * The path from root to leftmost leaf is computed by going left if a leaf child exists, and otherwise going right. When
 * we reach a leaf, it must be the leftmost leaf. A similar computation yields the nodes on the path from root to the
 * rightmost leaf. The time complexity is O(h + n +h) = O(n) where n and h are number of nodes and the height of the
 * tree, respectively.
 * The implementation is little tricky, because some nodes appear in multiple sequences. For example, leftmost node,
 * rightmost node and the root appear in two sequences.
 * We can simplify the above approach by computing the nodes on the path from the root to the leftmost leaf and the
 * leaves in the left subtree in one traversal. After that, we find the leaves in the right subtree followed by the nodes
 * from the rightmost leaf to the root with another traversal. We append the first and then the second sequences to root.
 *
 * TC: O(n)
 */

fun exteriorBinaryTree(root: TreeNode?): List<TreeNode> {
    val resultList = mutableListOf<TreeNode>()
    if (root == null) {
        return resultList
    }
    resultList.add(root)
    leftBoundary(root.left, resultList)
    leaves(root.left, resultList)
    leaves(root.right, resultList)
    rightBoundary(root.right, resultList)

    return resultList
}

fun leftBoundary(
    subtree: TreeNode?,
    resultList: MutableList<TreeNode>
) {
    if (subtree == null || (subtree.left == null && subtree.right == null)) {
        return
    }
    resultList.add(subtree)
    if (subtree.left != null) {
        leftBoundary(subtree.left, resultList)
    } else {
        leftBoundary(subtree.right, resultList)
    }
}

fun leaves(
    subtree: TreeNode?,
    resultList: MutableList<TreeNode>
) {
    if (subtree == null) {
        return
    }
    if (subtree.left == null && subtree.right == null) {
        resultList.add(subtree)
        return
    }
    leaves(subtree.left, resultList)
    leaves(subtree.right, resultList)
}

fun rightBoundary(
    subtree: TreeNode?,
    resultList: MutableList<TreeNode>
) {
    if (subtree == null || (subtree.left == null && subtree.right == null)) {
        return
    }

    if (subtree.right != null) {
        rightBoundary(subtree.right, resultList)
    } else {
        rightBoundary(subtree.left, resultList)
    }
    resultList.add(subtree)
}
