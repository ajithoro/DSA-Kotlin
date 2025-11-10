package leetcode.binary_tree.easy

import common.binary_tree.TreeNode

fun main() {

}

fun sumOfLeftLeaves(root: TreeNode?): Int {
    val resultList = mutableListOf<Int>()
    sumOfLeftLeavesHelper(root, resultList)

    return resultList.sum()
}

fun sumOfLeftLeavesHelper(root: TreeNode?, resultList: MutableList<Int>) {
    if (root == null) {
        return
    }
    root.left?.let {
        if (it.left == null && it.right == null) {
            resultList.add(it.`val`)
        }
    }
    sumOfLeftLeavesHelper(root.left, resultList)
    sumOfLeftLeavesHelper(root.right, resultList)
}
