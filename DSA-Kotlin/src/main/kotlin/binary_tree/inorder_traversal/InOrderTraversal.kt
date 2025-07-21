package org.example.binary_tree.inorder_traversal

import java.util.Stack

/**
 * Binary Tree InOrder Traversal
 */
fun main() {

}

/**
 * Recursive approach
 *
 * Complexity Analysis
 *
 * Time complexity: O(n)
 * The time complexity is O(n) because the recursive function is T(n)=2⋅T(n/2)+1.
 *
 * Space complexity: O(n)
 * The worst case space required is O(n), and in the average case it's O(logn) where n is number of nodes.
 */

class TreeNode(var `val`: Int) {
    var left: TreeNode? = null
    var right: TreeNode? = null
}

class Solution {
    fun inorderTraversal(root: TreeNode?): List<Int> {
        val result = mutableListOf<Int>()
        getInOrderList(root, result)
        return result
    }

    fun getInOrderList(root: TreeNode?, result: MutableList<Int>) {
        if (root == null) {
            return
        }

        getInOrderList(root.left, result)
        root.`val`.let { result.add(it) }
        getInOrderList(root.right, result)
    }
}

/**
 * Iterative approach
 *
 * Complexity Analysis
 *
 * Time complexity: O(n)
 * Space complexity: O(n)
 */

class TreeNodeWithStatus(var treeNode: TreeNode, var isProcessed: Boolean)

class SolutionIterative {
    fun inorderTraversal(root: TreeNode?): List<Int> {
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
}
