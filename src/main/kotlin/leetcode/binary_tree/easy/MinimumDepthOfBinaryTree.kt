package leetcode.binary_tree.easy

import common.binary_tree.TreeNode
import kotlin.math.min

fun main() {

}

fun minDepth(root: TreeNode?): Int {
    if (root == null) {
        return 0
    }

    return minDepthHelper(root)
}

fun minDepthHelper(root: TreeNode?): Int {
    if (root == null) {
        return Int.MAX_VALUE
    }
    if (root.left == null && root.right == null) {
        return 1
    }
    val leftHeight = minDepthHelper(root.left)
    val rightHeight = minDepthHelper(root.right)

    return min(leftHeight, rightHeight) + 1
}
