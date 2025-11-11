package leetcode.binary_tree.easy

import common.binary_tree.TreeNode

fun main() {

}

private fun postorderTraversal(root: TreeNode?): List<Int> {
    val result = mutableListOf<Int>()
    postorderTraversalHelper(root, result)

    return result
}

private fun postorderTraversalHelper(root: TreeNode?, result: MutableList<Int>) {
    if (root == null) {
        return
    }
    postorderTraversalHelper(root.left, result)
    postorderTraversalHelper(root.right, result)

    result.add(root.`val`)
}
