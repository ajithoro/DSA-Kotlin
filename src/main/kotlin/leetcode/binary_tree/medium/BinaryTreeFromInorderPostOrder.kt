package leetcode.binary_tree.medium

import common.binary_tree.TreeNode

fun main() {

}

private fun buildTree(inorder: IntArray, postorder: IntArray): TreeNode? {
    if (inorder.isEmpty()) {
        return null
    }
    val postOrderReversed = postorder.reversed().toIntArray()
    val mapInOrderItemsToIndex = inorder.mapIndexed { index , item -> item to index}.toMap()
    return buildTreeHelper(postOrderReversed, 0, postorder.size, 0, inorder.size, mapInOrderItemsToIndex)
}

private fun buildTreeHelper(postOrderReversed: IntArray, postOrderStart: Int, postOrderEnd: Int,
                    inOrderStart: Int, inOrderEnd: Int, mapInOrderItemsToIndex: Map<Int, Int>): TreeNode? {
    if (inOrderStart >= inOrderEnd || postOrderStart >= postOrderEnd) {
        return null
    }
    val rootIndex = mapInOrderItemsToIndex[postOrderReversed[postOrderStart]] ?: -1
    val rootValue = postOrderReversed[postOrderStart]
    val rightSubtreeSize = inOrderEnd - rootIndex - 1
    val leftSubtree = buildTreeHelper(postOrderReversed, postOrderStart + 1 + rightSubtreeSize,
        postOrderEnd, inOrderStart, rootIndex, mapInOrderItemsToIndex)
    val rightSubtree = buildTreeHelper(postOrderReversed, postOrderStart + 1, postOrderStart + 1 + rightSubtreeSize,
        rootIndex + 1, inOrderEnd, mapInOrderItemsToIndex)

    val treeNode = TreeNode(rootValue)
    treeNode.left = leftSubtree
    treeNode.right = rightSubtree

    return treeNode
}
