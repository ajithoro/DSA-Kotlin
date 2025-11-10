package leetcode.binary_tree.medium

import common.binary_tree.TreeNode
import kotlin.math.max
import kotlin.math.min

fun main() {

}

private fun lowestCommonAncestor(root: TreeNode?, p: TreeNode?, q: TreeNode?): TreeNode? {
    if (root == null) {
        return root
    }
    if (p == null || q == null) {
        return null
    }
    val smallValue = min(p.`val`, q.`val`)
    val bigValue = max(p.`val`, q.`val`)

    var treeNode: TreeNode? = root

    while (treeNode != null && treeNode.`val` !in smallValue..bigValue) {
        while (treeNode != null && treeNode.`val` < smallValue) {
            treeNode = treeNode?.right
        }

        while (treeNode != null && treeNode.`val` > bigValue) {
            treeNode = treeNode?.left
        }
    }

    return treeNode
}
