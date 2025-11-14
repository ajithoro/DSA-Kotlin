package leetcode.binary_tree.medium

import common.binary_tree.TreeNode

fun main() {

}

private  fun constructFromPrePost(preorder: IntArray, postorder: IntArray): TreeNode? {
    if (preorder.isEmpty()) {
        return null
    }
    // preorder = [1,2,4,5,3,6,7], postorder = [4,5,2,6,7,3,1], postorderRev = [1, 3, 7, 6, 2, 5, 4]
    return constructFromPrePostHelper(preorder, 0, preorder.size, postorder.reversed().toIntArray(), 0, postorder.size)
}

private fun constructFromPrePostHelper(preorder: IntArray, preStart: Int, preEnd: Int, postorderRev:IntArray, postStart:Int, postEnd: Int): TreeNode? {
    if (preStart >= preEnd || postStart >= postEnd) {
        return null
    }

    val rootValue = preorder[preStart]
    // Leaf node condition
    if (preStart + 1 == preEnd) {
        return TreeNode(rootValue)
    }
    val leftSubtreeRootIndex = postorderRev.indexOf(preorder[preStart + 1])
    val leftSubtreeSize = postEnd - leftSubtreeRootIndex
    val leftSubtree = constructFromPrePostHelper(preorder, preStart + 1, preStart + 1 + leftSubtreeSize,
        postorderRev, leftSubtreeRootIndex, postEnd)
    val rightSubtree = constructFromPrePostHelper(preorder, preStart + leftSubtreeSize + 1, preEnd, postorderRev, postStart + 1, leftSubtreeRootIndex)

    val treeNode = TreeNode(rootValue)
    treeNode.left = leftSubtree
    treeNode.right = rightSubtree
    return treeNode
}
