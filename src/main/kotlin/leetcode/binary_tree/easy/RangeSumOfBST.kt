package leetcode.binary_tree.easy

import common.binary_tree.TreeNode

fun main() {

}

private fun rangeSumBST(root: TreeNode?, low: Int, high: Int): Int {
    if (root == null) {
        return 0
    }
    if (root.`val` in low..high) {
        return root.`val` + rangeSumBST(root.left, low, high) + rangeSumBST(root.right, low, high)
    }
    return if (root.`val` < low) {
        rangeSumBST(root.right, low, high)
    } else {
        rangeSumBST(root.left, low, high)
    }
}
