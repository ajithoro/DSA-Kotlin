package books.elements_of_programming_interviews.binary_search_tree

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree

fun main() {
    println(findKLargestInBST(getBinaryTree(listOf(7,3,11,2,5,null, 17, null, null, null, null, 13)), 3))
    println(findKLargestInBST(getBinaryTree(listOf(7,3,11,2,5,null, 17, null, null, null, null, 13)), 5))
}
/**
 * Notes:
 */

/**
 * Recursive approach:
 * TC: O(h + k)
 * SC: O(h)
 */
fun findKLargestInBST(root: TreeNode?, k: Int): List<Int> {
    val resultList = mutableListOf<Int>()
    findKLargestInBSTHelper(root, k, resultList)
    return resultList
}

fun findKLargestInBSTHelper(
    root: TreeNode?,
    k: Int,
    resultList: MutableList<Int>
) {
    if (root != null && resultList.size < k) {
        findKLargestInBSTHelper(root.right, k, resultList)
        if (resultList.size < k) {
            resultList.add(root.`val`)
            findKLargestInBSTHelper(root.left, k, resultList)
        }
    }
}
