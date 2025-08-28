package org.horo.gfg.binary_search_trees

import org.horo.common.binary_search_trees.BstNode

fun main() {
    println(getBstFromSortedListRecursive(emptyList()).toString())
    println(getBstFromSortedListRecursive(listOf(1)).toString())
    println(getBstFromSortedListRecursive(listOf(1, 2, 3, 4, 5, 6, 7, 8, 9)).toString())
    println(getBstFromSortedListRecursive(listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)).toString())

    println(getBstFromSortedListIterative(emptyList()).toString())
    println(getBstFromSortedListIterative(listOf(1)).toString())
    println(getBstFromSortedListIterative(listOf(1, 2, 3, 4, 5, 6, 7, 8, 9)).toString())
    println(getBstFromSortedListIterative(listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)).toString())
}

/**
 * Recursive approach
 * Time Complexity: O(n)
 * Space Complexity: O(h) or O(n) TODO:
 */
fun getBstFromSortedListRecursive(list: List<Int>): BstNode? {
    if (list.isEmpty()) {
        return null
    }
    return getBstFromSortedList(list, 0, list.lastIndex)
}

private fun getBstFromSortedList(list: List<Int>, start: Int, end: Int): BstNode? {
    if (start > end) {
        return null
    }
    val mid = start + (end - start) / 2
    val node = BstNode(list[mid])
    node.left = getBstFromSortedList(list, start, mid - 1)
    node.right = getBstFromSortedList(list, mid + 1, end)
    return node
}

/**
 * Iterative Approach
 * Time Complexity: O(n)
 * Space Complexity: O(n) TODO:
 */
class BstNodeWrapper(val node: BstNode, val start: Int, val end: Int)

fun getBstFromSortedListIterative(list: List<Int>): BstNode? {
    if (list.isEmpty()) {
        return null
    }
    val mid = list.lastIndex / 2
    val rootNode = BstNode(list[mid])
    val wrapperRootNode = BstNodeWrapper(rootNode, 0, list.lastIndex)
    val queue = ArrayDeque<BstNodeWrapper>()
    queue.addLast(wrapperRootNode)

    while (queue.isNotEmpty()) {
        val wrapperNode = queue.removeFirst()
        val wrapperNodeIndex = wrapperNode.start + (wrapperNode.end - wrapperNode.start) / 2
        // if left subtree is present
        if (wrapperNode.start < wrapperNodeIndex) {
            val mid = wrapperNode.start + (wrapperNodeIndex - 1 - wrapperNode.start) / 2
            val leftNode = BstNode(list[mid])
            wrapperNode.node.left = leftNode
            val wrapperLeftNode = BstNodeWrapper(leftNode, wrapperNode.start, wrapperNodeIndex - 1)
            queue.addLast(wrapperLeftNode)
        }
        // if right subtree is present
        if (wrapperNode.end > wrapperNodeIndex) {
            val mid = wrapperNodeIndex + 1 + (wrapperNode.end - wrapperNodeIndex - 1) / 2
            val rightNode = BstNode(list[mid])
            wrapperNode.node.right = rightNode
            val wrapperRightNode = BstNodeWrapper(rightNode, wrapperNodeIndex + 1, wrapperNode.end)
            queue.addLast(wrapperRightNode)
        }
    }

    return rootNode
}
