package org.horo.leetcode.binary_tree.easy

import org.horo.common.binary_tree.TreeNode
import org.horo.common.binary_tree.getBinaryTree
import java.util.LinkedList

fun main() {
    println(isSameTree(getBinaryTree(listOf(1, 2, 3)), getBinaryTree(listOf(1, 2, 3))))
    println(isSameTree(getBinaryTree(listOf(1, 2)), getBinaryTree(listOf(1, null, 2))))
    println(isSameTree(getBinaryTree(listOf(1, 2, 1)), getBinaryTree(listOf(1, 1, 2))))

    println(isSameTreeIterative(getBinaryTree(listOf(1, 2, 3)), getBinaryTree(listOf(1, 2, 3))))
    println(isSameTreeIterative(getBinaryTree(listOf(1, 2)), getBinaryTree(listOf(1, null, 2))))
    println(isSameTreeIterative(getBinaryTree(listOf(1, 2, 1)), getBinaryTree(listOf(1, 1, 2))))
}

/**
 * Recursion
 * Time Complexity: O(n)
 * Space Complexity: O(h) h: height of the tree
 */

fun isSameTree(p: TreeNode?, q: TreeNode?): Boolean {
    if (p == null && q == null) {
        return true
    } else if (p != null && q != null) {
        return (p.`val` == q.`val`) && isSameTree(p.left, q.left) && isSameTree(p.right, q.right)
    }
    return false
}

/**
 * Iterative
 * TC: O(n)
 * SC: O(n) TODO: think about max element in a queue at any given time
 */
fun isSameTreeIterative(p: TreeNode?, q: TreeNode?): Boolean {
    if (p == null && q == null) {
        return true
    }
    if (p == null || q == null) {
        return false
    }
    val queueOfP = LinkedList<TreeNode>()
    val queueOfQ = LinkedList<TreeNode>()
    queueOfP.add(p)
    queueOfQ.add(q)

    while (queueOfP.isNotEmpty() && queueOfQ.isNotEmpty()) {
        val pNode = queueOfP.pop()
        val qNode = queueOfQ.pop()

        if (pNode.`val` != qNode.`val`) {
            return false
        }

        if ((pNode.left != null && qNode.left != null) || (pNode.left == null && qNode.left == null)) {
            pNode.left?.let { queueOfP.add(it) }
            qNode.left?.let { queueOfQ.add(it) }
        } else {
            return false
        }

        if ((pNode.right != null && qNode.right != null) || (pNode.right == null && qNode.right == null)) {
            pNode.right?.let { queueOfP.add(it) }
            qNode.right?.let { queueOfQ.add(it) }
        } else {
            return false
        }
    }
    return true
}
