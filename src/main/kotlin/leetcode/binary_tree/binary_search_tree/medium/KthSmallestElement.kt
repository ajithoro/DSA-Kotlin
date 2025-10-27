package leetcode.binary_tree.binary_search_tree.medium

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree

fun main() {
    val binaryTree = getBinaryTree(listOf(5, 3, 6, 2, 4, null, null, 1))
    println(kthSmallest(binaryTree, 3))
}

/**
 * TC: O(n)
 * SC: O(h)
 */
fun kthSmallest(root: TreeNode?, k: Int): Int {
    val resultList = mutableListOf<Int>()
    kthSmallestHelper(root, k, resultList)
    return resultList.last()
}

fun kthSmallestHelper(root: TreeNode?, k: Int, resultList: MutableList<Int>) {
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
