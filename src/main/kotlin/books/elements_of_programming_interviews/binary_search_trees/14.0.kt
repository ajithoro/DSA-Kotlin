package org.horo.books.elements_of_programming_interviews.binary_search_trees

import org.horo.common.binary_search_trees.BstNode
import org.horo.gfg.binary_search_trees.getBstFromSortedListRecursive

fun main() {
    println(searchBst(getBstFromSortedListRecursive(emptyList()), 2).toString())
    println(searchBst(getBstFromSortedListRecursive(List(10) { it + 1 }), 3).toString())
    println(searchBst(getBstFromSortedListRecursive(List(10) { it + 1 }), 11).toString())
}

/**
 * Time Complexity: O(h)
 * Since program descends tree on each step and spends O(1) time in each level
 * Space Complexity: O(h)
 */
fun searchBst(root: BstNode?, key: Int): BstNode? {
    if (root == null || root.`val` == key) {
        return root
    }
    return if (key < root.`val`) {
        searchBst(root.left, key)
    } else {
        searchBst(root.right, key)
    }
}
