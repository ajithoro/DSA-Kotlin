package leetcode.binary_tree.easy

import common.binary_tree.TreeNode

fun main() {

}

private fun evaluateTree(root: TreeNode?): Boolean {
    if (root == null) {
        return false
    }
    if (root.left == null && root.right == null) {
        return if (root.`val` == 0) false else true
    }

    return if (root.`val` == 2) (evaluateTree(root.left) || evaluateTree(root.right)) else
        (evaluateTree(root.left) && evaluateTree(root.right))
}
