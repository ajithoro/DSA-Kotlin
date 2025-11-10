package leetcode.binary_tree.medium

import common.binary_tree.TreeNode

fun main() {

}

private fun kthSmallest(root: TreeNode?, k: Int): Int {
    val resultList = mutableListOf<Int>()
    kthSmallestHelper(root, k, resultList)
    return resultList.last()
}

private fun kthSmallestHelper(root: TreeNode?, k: Int, resultList: MutableList<Int>) {
    if (root == null) {
        return
    }

    if (resultList.size < k) {
        kthSmallestHelper(root.left, k, resultList)
        if (resultList.size < k) {
            resultList.add(root.`val`)
            kthSmallestHelper(root.right, k, resultList)
        }
    }
}
