package org.horo.leetcode.binary_tree.easy

import org.horo.common.binary_tree.TreeNode
import org.horo.common.binary_tree.getBinaryTree
import java.util.LinkedList
import kotlin.math.max

fun main() {
    println(maxDepthRecursive(getBinaryTree(listOf(3, 9, 20, null, null, 15, 7))))
    println(maxDepthRecursive(getBinaryTree(listOf(1, null, 2))))

    println(maxDepthIterative(getBinaryTree(listOf(3, 9, 20, null, null, 15, 7))))
    println(maxDepthIterative(getBinaryTree(listOf(1, null, 2))))
}

/**
 * Recursion
 * Time Complexity: O(n)
 * Space Complexity: O(h) h: height of the tree
 */

fun maxDepthRecursive(root: TreeNode?): Int {
    if (root == null) {
        return 0
    }

    return max(maxDepthRecursive(root.left), maxDepthRecursive(root.right)) + 1
}

/**
 * Iterative
 * Time Complexity: O(n)
 * Space Complexity: O(n) TODO: think about max element in queue at a given time
 */
class NodeWithDepth(val node: TreeNode, val depth: Int)

fun maxDepthIterative(root: TreeNode?): Int {
    if (root == null) {
        return 0
    }
    val queue = LinkedList<NodeWithDepth>()
    queue.add(NodeWithDepth(root, 1))
    var result = 1

    while (queue.isNotEmpty()) {
        val nodeWithDepth = queue.pop()
        result = nodeWithDepth.depth
        nodeWithDepth.node.left?.let { queue.add(NodeWithDepth(it, nodeWithDepth.depth + 1)) }
        nodeWithDepth.node.right?.let { queue.add(NodeWithDepth(it, nodeWithDepth.depth + 1)) }
    }

    return result
}
