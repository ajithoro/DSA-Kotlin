package books.elements_of_programming_interviews.binary_search_tree

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree
import common.binary_tree.searchKeyInBinaryTree
import kotlin.math.max
import kotlin.math.min

fun main() {
    // TODO: create function to get BST
    /*
    val binaryTree = getBinaryTreeWithParent(listOf(3, 1, 5, 0, 2, 4, 6))
    println(binaryTree)
    val node0 = searchKeyInBinaryTree(binaryTree, 5)
    val node1 = searchKeyInBinaryTree(binaryTree, 6)
    println(node0)
    println(node1)
    println(lcaInBST(binaryTree, node0!!, node1!!))
    */

    val binaryTree = getBinaryTree(listOf(6, 2, 8, 0, 4, 7, 9, null, null, 3, 5))
    println(binaryTree)
    val node0 = searchKeyInBinaryTree(binaryTree, 3)
    val node1 = searchKeyInBinaryTree(binaryTree, 5)
    print(lcaInBST(binaryTree, node0!!, node1!!))
}

/**
 * Precondition: Distinct keys in BST
 * TC: O(h)
 * SC: O(1)
 */
/**
 * As per book
 * Check LCAInBST.kt in leet code section
 */

fun lcaInBST(root: TreeNode?, node0: TreeNode, node1: TreeNode): TreeNode? {
    val smallValue = min(node0.`val`, node1.`val`)
    val bigValue = max(node0.`val`, node1.`val`)
    var lca: TreeNode? = root

    if (lca == null) {
        return lca
    }

    while (lca?.`val` !in smallValue..bigValue) {
        lca?.`val`?.let {
            if (it < smallValue) {
                lca = lca.right
            }
            if (it > bigValue) {
                lca = lca?.left
            }
        }
    }

    return lca
}
