package leetcode.binary_tree.easy

import common.binary_tree.TreeNode

fun main() {

}

fun isSymmetric(root: TreeNode?): Boolean {
    if (root == null) {
        return true
    }

    return checkSymmetric(root.left, root.right)
}

fun checkSymmetric(leftSubtree: TreeNode?, rightSubtree: TreeNode?): Boolean {
    if (leftSubtree == null && rightSubtree == null) {
        return true
    }
    if (leftSubtree == null || rightSubtree == null) {
        return false
    }

    return leftSubtree.`val` == rightSubtree.`val`
            && checkSymmetric(leftSubtree.left, rightSubtree.right)
            && checkSymmetric(leftSubtree.right, rightSubtree.left)
}
