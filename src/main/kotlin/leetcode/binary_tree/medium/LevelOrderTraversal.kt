package leetcode.binary_tree.medium

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree
import java.util.LinkedList

fun main() {
    println(levelOrderRecursive(getBinaryTree(listOf(3,9,20,null,null,15,7))))
    println(levelOrderRecursive(getBinaryTree(listOf(1))))
    println(levelOrderRecursive(getBinaryTree(emptyList())))

    println(levelOrderIterative(getBinaryTree(listOf(3,9,20,null,null,15,7))))
    println(levelOrderIterative(getBinaryTree(listOf(1))))
    println(levelOrderIterative(getBinaryTree(emptyList())))

    println(levelOrderIterativeWithWrapperClass(getBinaryTree(listOf(3,9,20,null,null,15,7))))
    println(levelOrderIterativeWithWrapperClass(getBinaryTree(listOf(1))))
    println(levelOrderIterativeWithWrapperClass(getBinaryTree(emptyList())))
}

/**
 * Recursive
 * TC: O(n)
 * SC: O(h)
 */
fun levelOrderRecursive(root: TreeNode?): List<List<Int>> {
    val result = mutableListOf<MutableList<Int>>()
    levelOrderHelper(root, 0, result)
    return result
}

private fun levelOrderHelper(root: TreeNode?, level: Int, result: MutableList<MutableList<Int>>) {
    if (root == null) {
        return
    }
    if (level == result.size) {
        result.add(mutableListOf())
    }
    result[level].add(root.`val`)
    levelOrderHelper(root.left, level + 1, result)
    levelOrderHelper(root.right, level + 1, result)
}

/**
 * Iterative
 * TC: O(n)
 * SC: O(n)
 */
fun levelOrderIterative(root: TreeNode?): List<List<Int>> {
    val result = mutableListOf<MutableList<Int>>()

    if (root == null) {
        return result
    }
    val queue = LinkedList<TreeNode>()
    queue.add(root)
    var level = 0

    while (queue.isNotEmpty()) {
        val size = queue.size
        if (level == result.size) {
            result.add(mutableListOf())
        }
        for (i in 0..<size) {
            val node = queue.poll()
            result[level].add(node.`val`)
            node.left?.let { queue.add(it) }
            node.right?.let { queue.add(it)}
        }
        level++
    }

    return result
}

/**
 * Iterative with wrapper class
 * TC: O(n)
 * SC: O(n)
 */
fun levelOrderIterativeWithWrapperClass(root: TreeNode?): List<List<Int>> {
    val result = mutableListOf<MutableList<Int>>()

    if (root == null) {
        return result
    }
    val queue = LinkedList<WrapperTreeNode>()
    queue.add(WrapperTreeNode(root, 0))

    while (queue.isNotEmpty()) {
        val wrapperNode = queue.poll()
        if (wrapperNode.level == result.size) {
            result.add(mutableListOf())
        }

        result[wrapperNode.level].add(wrapperNode.node.`val`)
        wrapperNode.node.left?.let { queue.add(WrapperTreeNode(it, wrapperNode.level + 1)) }
        wrapperNode.node.right?.let { queue.add(WrapperTreeNode(it, wrapperNode.level + 1)) }
    }

    return result
}

class WrapperTreeNode(val node: TreeNode, val level: Int)
