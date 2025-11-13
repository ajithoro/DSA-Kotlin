package books.elements_of_programming_interviews.binary_search_tree

import common.binary_tree.TreeNode

fun main() {
    println(buildMinHeightBSTFromSortedArray(List(11) { it + 1}))
    println(buildMinHeightBSTFromSortedArray(List(10) { it + 1}))
}

/**
 * Hint: which element should be the root?
 *
 * The time complexity T(n) satisfies the recurrence T(n) = 2T(n/2) + O(1), which solves to T(n) = O(n)
 */
private fun buildMinHeightBSTFromSortedArray(sortedList: List<Int>): TreeNode? {
    if (sortedList.isEmpty()) {
        return null
    }
    return buildMinHeightBSTFromSortedSubArray(sortedList, 0, sortedList.size)
}

// Build a min-height BST over the entries in sortedList.subList(start, end-1)
private fun buildMinHeightBSTFromSortedSubArray(sortedSubList: List<Int>, start: Int, end: Int): TreeNode? {
    if (start >= end) {
        return null
    }
    val mid = start + ((end - start) / 2)
    val leftSubtree = buildMinHeightBSTFromSortedSubArray(sortedSubList, start, mid)
    val rightSubtree = buildMinHeightBSTFromSortedSubArray(sortedSubList, mid + 1, end)

    return TreeNode(sortedSubList[mid], leftSubtree, rightSubtree)
}
