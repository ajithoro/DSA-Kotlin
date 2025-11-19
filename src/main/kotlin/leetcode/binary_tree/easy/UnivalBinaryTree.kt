package leetcode.binary_tree.easy

import common.binary_tree.TreeNode

fun main() {

}

private  fun isUnivalTree(root: TreeNode?): Boolean {
    if (root == null) {
        return true
    }

    return isUnivalTreeHelper(root, root.`val`)
}

private fun isUnivalTreeHelper(root: TreeNode?, key: Int) : Boolean {
    if (root == null) {
        return true
    }
    if (root.`val` != key) {
        return false
    }
    return isUnivalTreeHelper(root.left, key) && isUnivalTreeHelper(root.right, key)
}
