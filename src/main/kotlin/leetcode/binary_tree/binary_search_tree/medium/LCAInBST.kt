package leetcode.binary_tree.binary_search_tree.medium

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree
import common.binary_tree.searchKeyInBinaryTree
import kotlin.math.max
import kotlin.math.min

fun main() {
    //TODO: get bst
    val binaryTree = getBinaryTree(listOf(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5))
    println(binaryTree)
    val node0 = searchKeyInBinaryTree(binaryTree, 3)
    val node1 = searchKeyInBinaryTree(binaryTree, 5)
    println(node0)
    println(node1)
    println(
        lowestCommonAncestor(
            binaryTree,
            node0,
            node1
        )
    )
}

/**
 * Precondition: All unique keys in BST
 * TC: O(h)
 * SC: O(1)
 */
fun lowestCommonAncestor(root: TreeNode?, p: TreeNode?, q: TreeNode?): TreeNode? {
    if (root == null) {
        return root
    }
    if (p == null || q == null) {
        return null
    }
    val smallValue = min(p.`val`, q.`val`)
    val bigValue = max(p.`val`, q.`val`)

    var treeNode: TreeNode? = root

    while ((treeNode != null && (treeNode.`val` !in smallValue..bigValue))) {

        while (treeNode != null && treeNode.`val` < smallValue) {
            treeNode = treeNode.right
        }

        while (treeNode != null && treeNode.`val` > bigValue) {
            treeNode = treeNode.left
        }
    }

    return treeNode
}
