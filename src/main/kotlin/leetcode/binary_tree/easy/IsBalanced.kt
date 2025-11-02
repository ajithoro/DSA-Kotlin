package leetcode.binary_tree.easy

import common.binary_tree.TreeNode
import kotlin.math.abs
import kotlin.math.max


class Solution {
    class TreeNodeWithStatus(val node: TreeNode?, val height: Int, val isBalanced: Boolean)

    fun isBalanced(root: TreeNode?): Boolean {

        return isBalancedHelper(root).isBalanced
    }

    fun isBalancedHelper(root: TreeNode?): TreeNodeWithStatus {
        if (root == null) {
            return TreeNodeWithStatus(root, -1, true)
        }
        val leftSubtree = isBalancedHelper(root.left)
        if (!leftSubtree.isBalanced) {
            return leftSubtree
        }
        val rightSubtree = isBalancedHelper(root.right)
        if (!rightSubtree.isBalanced) {
            return rightSubtree
        }
        val height = max(leftSubtree.height, rightSubtree.height) + 1
        val isBalanced = abs(leftSubtree.height - rightSubtree.height) <= 1

        return TreeNodeWithStatus(root, height, isBalanced)

    }
}
