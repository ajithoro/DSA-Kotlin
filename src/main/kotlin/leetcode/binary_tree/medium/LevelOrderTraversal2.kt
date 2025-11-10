package leetcode.binary_tree.medium

import common.binary_tree.TreeNode

fun main() {

}

private fun levelOrderBottom(root: TreeNode?): List<List<Int>> {
    val resultList = mutableListOf<MutableList<Int>>()
    levelOrderBottomHelper(root, 0, resultList)
    return resultList.reversed()
}

private fun levelOrderBottomHelper(root: TreeNode?, level: Int, resultList: MutableList<MutableList<Int>>) {
    if (root == null) {
        return
    }
    if (resultList.size == level) {
        resultList.add(mutableListOf())
    }
    resultList[level].add(root.`val`)
    levelOrderBottomHelper(root.left, level + 1, resultList)
    levelOrderBottomHelper(root.right, level + 1, resultList)
}
