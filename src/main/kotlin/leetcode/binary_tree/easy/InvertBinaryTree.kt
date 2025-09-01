package leetcode.binary_tree.easy

import org.horo.common.binary_tree.TreeNode
import org.horo.common.binary_tree.getBinaryTree
import java.util.LinkedList

fun main() {
    println(invertBinaryTreeRecursive(getBinaryTree(listOf(4,2,7,1,3,6,9))).toString())
    println(invertBinaryTreeRecursive(getBinaryTree(listOf(2,1,3))).toString())
    println(invertBinaryTreeRecursive(getBinaryTree(emptyList())).toString())

    println(invertBinaryTreeIterative(getBinaryTree(listOf(4,2,7,1,3,6,9))).toString())
    println(invertBinaryTreeIterative(getBinaryTree(listOf(2,1,3))).toString())
    println(invertBinaryTreeIterative(getBinaryTree(emptyList())).toString())
}

/**
 * Recursive
 * TC: O(n)
 * SC: O(h)
 */
fun invertBinaryTreeRecursive(root: TreeNode?): TreeNode? {
    invertBinaryTreeRecursiveHelper(root)
    return root
}

private fun invertBinaryTreeRecursiveHelper(root: TreeNode?) {
    if (root == null) {
        return
    }
    root.left = root.right.also { root.right = root.left }
    invertBinaryTreeRecursiveHelper(root.left)
    invertBinaryTreeRecursiveHelper(root.right)
}

/**
 * Iterative
 * TC: O(n)
 * SC: O(n)
 */
fun invertBinaryTreeIterative(root: TreeNode?): TreeNode? {
    if (root == null) {
        return root
    }
    val queue = LinkedList<TreeNode>()
    queue.add(root)

    while (queue.isNotEmpty()) {
        val node = queue.poll()
        node.left = node.right.also { node.right = node.left }
        node.left?.let { queue.add(it) }
        node.right?.let { queue.add(it) }
    }

    return root
}
