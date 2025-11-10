package leetcode.binary_tree.medium

import common.binary_tree.TreeNode
import java.util.*

fun main() {

}

private fun isValidBSTRecursive(root: TreeNode?): Boolean {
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

/**
 * Iterative
 */

private class QueueEntry(val node: TreeNode, val lowerBound: Int, val upperBound: Int)

private fun isValidBSTIterative(root: TreeNode?): Boolean {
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
