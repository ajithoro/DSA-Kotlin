package leetcode.binary_tree.medium

import common.binary_tree.TreeNode

fun main() {

}

/**
 * TC: O(n)
 * SC: O(n)
 */

private fun buildTree(preorder: IntArray, inorder: IntArray): TreeNode? {
    if (preorder.isEmpty()) {
        return null
    }

    val nodeToInorderIndexMap = inorder.mapIndexed { index, item -> item to index }.toMap()

    return buildTreeHelper(
        preorder,
        0,
        preorder.size,
        0,
        inorder.size,
        nodeToInorderIndexMap
    )

}

private fun buildTreeHelper(
    preorder: IntArray,
    preorderStart: Int,
    preorderEnd: Int,
    inorderStart: Int,
    inorderEnd: Int,
    nodeToInorderIndexMap: Map<Int, Int>
): TreeNode? {
    if (preorderEnd <= preorderStart || inorderEnd <= inorderStart) {
        return null
    }
    val rootInorderIndex = nodeToInorderIndexMap[preorder[preorderStart]] ?: 0
    val leftSubtreeSize = rootInorderIndex - inorderStart

    val rootNode = TreeNode(preorder[preorderStart])
    rootNode.left = buildTreeHelper(
        preorder,
        preorderStart + 1,
        preorderStart + 1 + leftSubtreeSize,
        inorderStart,
        inorderStart + leftSubtreeSize,
        nodeToInorderIndexMap
    )
    rootNode.right = buildTreeHelper(
        preorder,
        preorderStart + 1 + leftSubtreeSize,
        preorderEnd,
        rootInorderIndex + 1,
        inorderEnd,
        nodeToInorderIndexMap
    )
    return rootNode
}
