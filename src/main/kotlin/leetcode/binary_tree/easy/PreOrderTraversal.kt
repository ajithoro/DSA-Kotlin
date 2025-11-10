package leetcode.binary_tree.easy

import common.binary_tree.TreeNode

fun main() {

}

fun preorderTraversal(root: TreeNode?): List<Int> {
    val resultList = mutableListOf<Int>()
    preorderTraversalHelper(root, resultList)
    return resultList
}

fun preorderTraversalHelper(root: TreeNode?, resultList: MutableList<Int>) {
    if (root == null) {
        return
    }
    resultList.add(root.`val`)
    preorderTraversalHelper(root.left, resultList)
    preorderTraversalHelper(root.right, resultList)
}
