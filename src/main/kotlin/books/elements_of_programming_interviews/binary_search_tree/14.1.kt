package books.elements_of_programming_interviews.binary_search_tree

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree
import java.util.LinkedList

fun main() {
    println(isBinaryTreeBST(getBinaryTree(listOf(4, 2, 5, 1, 3, null, 6))))
    println(isBinaryTreeBST(getBinaryTree(listOf(4, 2, 5, 1, 3, 6, 6))))
    println(isBinaryTreeBSTIterative(getBinaryTree(listOf(4, 2, 5, 1, 3, null, 6))))
    println(isBinaryTreeBSTIterative(getBinaryTree(listOf(4, 2, 5, 1, 3, 6, 6))))

    println(isBinaryTreeBSTIterative(getBinaryTree(listOf(1, 1, null))))
}

/**
 * NOTES:
 * Inorder traversal could be used, but it is not efficient rather use BFS
 */

/**
 * Recursive
 * TC: O(n)
 * SC: O(h)
 */

fun isBinaryTreeBST(root: TreeNode?): Boolean {
    return isKeysInRange(root, Int.MIN_VALUE, Int.MAX_VALUE)
}

private fun isKeysInRange(root: TreeNode?, lowerBound: Int, upperBound: Int): Boolean {
    if (root == null) {
        return true
    } else if (root.`val` !in lowerBound..upperBound) {
        return false
    }

    return isKeysInRange(root.left, lowerBound, root.`val`)
            && isKeysInRange(root.right, root.`val`, upperBound)
}

/**
 * Iterative
 * TC: O(n)
 * SC: O(n)
 */
class QueueEntry(val node: TreeNode, val lowerBound: Int, val upperBound: Int)

fun isBinaryTreeBSTIterative(root: TreeNode?): Boolean {
    if (root == null) {
        return true
    }
    val queue = LinkedList<QueueEntry>()
    queue.add(QueueEntry(root, Int.MIN_VALUE, Int.MAX_VALUE))

    while (queue.isNotEmpty()) {
        val queueEntry = queue.poll()
        queueEntry.node.left?.let {
            if (it.`val` > queueEntry.node.`val` || it.`val` < queueEntry.lowerBound) {
                return false
            }
            queue.add(QueueEntry(it, queueEntry.lowerBound, queueEntry.node.`val`))
        }
        queueEntry.node.right?.let {
            if (it.`val` < queueEntry.node.`val` || it.`val` > queueEntry.upperBound) {
                return false
            }
            queue.add(QueueEntry(it, queueEntry.node.`val`, queueEntry.upperBound))
        }
    }
    return true
}
