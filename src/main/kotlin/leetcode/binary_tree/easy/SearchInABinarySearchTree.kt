package leetcode.binary_tree.easy

import common.binary_tree.TreeNode

fun main() {

}

fun searchBST(root: TreeNode?, `val`: Int): TreeNode? {
    return searchBSTHelper(root, `val`, Int.MIN_VALUE, Int.MAX_VALUE)
}

fun searchBSTHelper(root: TreeNode?, `val`: Int, lowerBound: Int, upperBound: Int): TreeNode? {
    if (root == null || root.`val` !in lowerBound..upperBound) {
        return null
    }
    if (root.`val` == `val`) {
        return root
    }
    if (root.`val` > `val`) {
        return searchBSTHelper(root.left, `val`, lowerBound, root.`val`)
    } else {
        return searchBSTHelper(root.right, `val`, root.`val`, upperBound)
    }
}
