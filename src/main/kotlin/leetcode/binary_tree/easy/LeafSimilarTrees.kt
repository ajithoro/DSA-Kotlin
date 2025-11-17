package leetcode.binary_tree.easy

import common.binary_tree.TreeNode

fun main() {

}

private  fun leafSimilar(root1: TreeNode?, root2: TreeNode?): Boolean {
    val result1: MutableList<Int> = mutableListOf()
    val result2: MutableList<Int> = mutableListOf()
    getLeafNodes(root1, result1)
    getLeafNodes(root2, result2)

    return result1 == result2
}

private fun getLeafNodes(root: TreeNode?, result: MutableList<Int>) {
    if (root == null) {
        return
    }
    if (root.left == null && root.right == null) {
        result.add(root.`val`)
    }
    getLeafNodes(root.left, result)
    getLeafNodes(root.right, result)
}
