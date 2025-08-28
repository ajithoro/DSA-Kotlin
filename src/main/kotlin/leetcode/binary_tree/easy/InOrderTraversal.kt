package org.horo.leetcode.binary_tree.easy

import org.horo.common.binary_tree.TreeNode
import org.horo.common.binary_tree.getBinaryTree
import java.util.Stack

fun main() {
    println(inorderTraversalRecursive(getBinaryTree(emptyList())))
    println(inorderTraversalRecursive(getBinaryTree(listOf(null))))
    println(inorderTraversalRecursive(getBinaryTree(listOf(1, null, 2, 3))))
    println(inorderTraversalRecursive(getBinaryTree(listOf(1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9))))

    println(inorderTraversalIterative(getBinaryTree(emptyList())))
    println(inorderTraversalIterative(getBinaryTree(listOf(null))))
    println(inorderTraversalIterative(getBinaryTree(listOf(1, null, 2, 3))))
    println(inorderTraversalIterative(getBinaryTree(listOf(1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9))))

    println(inorderTraversalMorrisTraversal(getBinaryTree(emptyList())))
    println(inorderTraversalMorrisTraversal(getBinaryTree(listOf(null))))
    println(inorderTraversalMorrisTraversal(getBinaryTree(listOf(1, null, 2, 3))))
    println(inorderTraversalMorrisTraversal(getBinaryTree(listOf(1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9))))
}

/**
 * Recursive approach
 *
 * Time complexity: O(n)
 * The time complexity is O(n) because the recursive function is T(n)=2⋅T(n/2)+1.
 *
 * Space complexity: O(n)
 * The worst case space required is O(n), and in the average case it's O(logn) where n is number of nodes.
 */

fun inorderTraversalRecursive(root: TreeNode?): List<Int> {
    val result = mutableListOf<Int>()
    getInOrderList(root, result)
    return result
}

private fun getInOrderList(root: TreeNode?, result: MutableList<Int>) {
    if (root == null) {
        return
    }

    getInOrderList(root.left, result)
    result.add(root.`val`)
    getInOrderList(root.right, result)
}

/**
 * Iterative approach
 *
 * Time complexity: O(n)
 * Space complexity: O(n)
 */

class TreeNodeWithStatus(var treeNode: TreeNode, var isProcessed: Boolean)

fun inorderTraversalIterative(root: TreeNode?): List<Int> {
    val result = mutableListOf<Int>()
    if (root == null) {
        return result
    }
    val treeNode = TreeNodeWithStatus(root, false)
    val stack = Stack<TreeNodeWithStatus>()
    stack.push(treeNode)

    while (stack.isNotEmpty()) {
        val item = stack.pop()

        if (item.isProcessed) {
            result.add(item.treeNode.`val`)
        } else {
            item.isProcessed = true
            item.treeNode.right?.let { stack.push(TreeNodeWithStatus(it, false)) }
            stack.push(item)
            item.treeNode.left?.let { stack.push(TreeNodeWithStatus(it, false)) }
        }
    }
    return result
}

/**
 * Morris Traversal
 *
 * In this method, we have to use a new data structure - Threaded Binary Tree, and the strategy is as follows:
 *
 * Step 1: Initialize current as root
 * Step 2: While current is not NULL,
 *
 * If current does not have left child
 *     a. Add current’s value
 *     b. Go to the right, i.e., current = current.right
 * Else
 *     a. In current's left subtree, make current the right child of the rightmost node
 *     b. Go to this left child, i.e., current = current.left
 *
 * For more details, please check
 * https://en.wikipedia.org/wiki/Threaded_binary_tree and
 * https://stackoverflow.com/questions/5502916/explain-morris-inorder-tree-traversal-without-using-stacks-or-recursion
 *
 * Complexity Analysis
 *
 * Time complexity: O(n)
 *
 * To prove that the time complexity is O(n), the biggest problem lies in finding the time complexity of finding the
 * predecessor nodes of all the nodes in the binary tree. Intuitively, the complexity is O(nlogn), because to find the
 * predecessor node for a single node related to the height of the tree. But in fact, finding the predecessor nodes for
 * all nodes only needs O(n) time. Because a binary Tree with n nodes has n−1 edges, the whole processing for each
 * edges up to 2 times, one is to locate a node, and the other is to find the predecessor node. So the complexity
 * is O(n).
 *
 * Space complexity: O(1)
 *
 * Extra space is only allocated for the ArrayList of size n, however the output does not count towards the space
 * complexity.
 */

fun inorderTraversalMorrisTraversal(root: TreeNode?): List<Int> {
    val result = mutableListOf<Int>()
    var current = root
    var predecessor: TreeNode?

    while (current != null) {
        if (current.left == null) {
            result.add(current.`val`)
            current = current.right
        } else {
            predecessor = current.left
            // Find the rightmost node in the left subtree, or the node that already points to curr
            while (predecessor?.right != null && predecessor.right != current) {
                predecessor = predecessor.right
            }

            if (predecessor?.right == null) {
                // Establish a temporary thread back to the current node
                predecessor?.right = current
                current = current.left
            } else {
                // The thread already exists, which means we've returned to curr after visiting left subtree
                predecessor.right = null // Restore the tree
                result.add(current.`val`) // Add the current node to result
                current = current.right // Move to the right subtree
            }
        }
    }

    return result
}
