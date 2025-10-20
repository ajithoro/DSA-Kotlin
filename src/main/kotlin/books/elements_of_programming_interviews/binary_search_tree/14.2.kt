package books.elements_of_programming_interviews.binary_search_tree

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree

fun main() {
    println(findFirstGreaterThanK(getBinaryTree(listOf(10, 5, 15, 2, 6, 11, 17)), 12)?.`val`)
    println(findFirstGreaterThanK(getBinaryTree(listOf(10, 5, 15, 2, 6, 11, 17)), 3)?.`val`)
}

/**
 * TC: O(h)
 * SC: O(1)
 */
fun findFirstGreaterThanK(root: TreeNode?, k: Int): TreeNode? {
    var subtree = root
    var firstSoFar: TreeNode? = null

    while (subtree != null) {
        if (subtree.`val` > k) {
            firstSoFar = subtree
            subtree = subtree.left
        } else { // Root and all keys in left-subtree are <=k, so skip them
            subtree = subtree.right
        }
    }
    return firstSoFar
}
