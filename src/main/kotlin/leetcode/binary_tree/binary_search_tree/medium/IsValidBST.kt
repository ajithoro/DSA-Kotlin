package leetcode.binary_tree.binary_search_tree.medium

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree
import java.util.*

fun main() {
    println(isValidBST(getBinaryTree(listOf(4, 2, 5, 1, 3, null, 6))))
    println(isValidBST(getBinaryTree(listOf(2, 2, 2))))
    println(isValidBST(getBinaryTree(listOf(1, 1))))
    println(isValidBST(getBinaryTree(listOf(5, 4, 6, null, null, 3, 7))))
    println(isValidBST(getBinaryTree(listOf(3, 1, 5, 0, 2, 4, 6, null, null, null, 3))))

    println(isValidBSTRecursive(getBinaryTree(listOf(3, 1, 5, 0, 2, 4, 6, null, null, null, 3))))
}
/**
 * Notes:
 *
 * BST definition here: left subtree keys are strictly less than parent key
 * and right subtree keys are strictly greater than parent key
 */

/**
 * Iterative
 * TC: O(n)
 * SC: O(n)
 */

class QueueEntry(val node: TreeNode, val lowerBound: Int, val upperBound: Int) {
    override fun toString(): String {
        return "QueueEntry(val = ${node.`val`}, lowerBound = $lowerBound, upperBound = $upperBound)"
    }
}

fun isValidBST(root: TreeNode?): Boolean {
    if (root == null) {
        return true
    }
    val queue = LinkedList<QueueEntry>()
    queue.add(QueueEntry(root, Int.MIN_VALUE, Int.MAX_VALUE))

    while (queue.isNotEmpty()) {
        val queueEntry = queue.poll()
        queueEntry.node.left?.let {
            if (it.`val` >= queueEntry.node.`val` || it.`val` < queueEntry.lowerBound) {
                return false
            }
            queue.add(QueueEntry(it, queueEntry.lowerBound, queueEntry.node.`val` - 1))
        }
        queueEntry.node.right?.let {
            if (it.`val` <= queueEntry.node.`val` || it.`val` > queueEntry.upperBound) {
                return false
            }
            queue.add(QueueEntry(it, queueEntry.node.`val` + 1, queueEntry.upperBound))
        }
    }
    return true
}

/**
 * Recursive
 * TC: O(n)
 * SC: O(h)
 */
fun isValidBSTRecursive(root: TreeNode?): Boolean {
    return isKeysInRange(root, Int.MIN_VALUE, Int.MAX_VALUE)
}

fun isKeysInRange(root: TreeNode?, lowerBound: Int, upperBound: Int): Boolean {
    if (root == null) {
        return true
    }
    root.left?.let {
        if (it.`val` >= root.`val` || it.`val` < lowerBound) {
            return false
        }
    }
    root.right?.let {
        if (it.`val` <= root.`val` || it.`val` > upperBound) {
            return false
        }
    }
    return isKeysInRange(root.left, lowerBound, root.`val` - 1)
            && isKeysInRange(root.right, root.`val` + 1, upperBound)
}
