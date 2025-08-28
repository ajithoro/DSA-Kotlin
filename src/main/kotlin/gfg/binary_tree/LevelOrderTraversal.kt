package org.horo.gfg.binary_tree

import org.horo.common.binary_tree.TreeNode
import org.horo.common.binary_tree.getBinaryTree


fun main() {
    println(levelOrderTraversalRecursive(getBinaryTree(emptyList())))
    println(levelOrderTraversalRecursive(getBinaryTree(List(15) { it + 1 })))

    println(levelOrderTraversalIterative(getBinaryTree(emptyList())))
    println(levelOrderTraversalIterative(getBinaryTree(List(15) { it + 1 })))
}

/**
 * Recursive approach
 * Time Complexity: O(n)
 * Space Complexity: O(h)
 */
fun levelOrderTraversalRecursive(root: TreeNode?): List<Int> {
    val result = mutableListOf<MutableList<Int>>()
    levelOrderTraversalHelper(root, 0, result)
    return result.flatten()
}

private fun levelOrderTraversalHelper(root: TreeNode?, level: Int, result: MutableList<MutableList<Int>>) {
    if (root == null) {
        return
    }
    if (level == result.size) {
        result.add(mutableListOf())
    }
    result[level].add(root.`val`)
    levelOrderTraversalHelper(root.left, level + 1, result)
    levelOrderTraversalHelper(root.right, level + 1, result)
}

/**
 * Iterative approach
 * Time Complexity: O(n)
 * Space Complexity: O(n) TODO: read about max element in queue at any moment
 */
fun levelOrderTraversalIterative(root: TreeNode?): List<Int> {
    val result = mutableListOf<Int>()
    if (root == null) {
        return result
    }
    val queue = ArrayDeque<TreeNode>()
    queue.add(root)
    while (queue.isNotEmpty()) {
        val node = queue.removeFirst()
        result.add(node.`val`)
        node.left?.let { queue.add(it) }
        node.right?.let { queue.add(it) }
    }

    return result
}
