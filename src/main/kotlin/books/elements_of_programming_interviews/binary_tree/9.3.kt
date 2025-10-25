package books.elements_of_programming_interviews.binary_tree

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree
import common.binary_tree.searchKeyInBinaryTree

fun main() {
    val list = listOf(6, 271, 561, 28, 0, null, 3, null, null, null, null, 17)
    println(searchKeyInBinaryTree(getBinaryTree(list), key = 0))
    println(searchKeyInBinaryTree(getBinaryTree(list), key = 3))
    println(lca(getBinaryTree(list), searchKeyInBinaryTree(getBinaryTree(list), key = 271)!!,
        searchKeyInBinaryTree(getBinaryTree(list), key = 0)!!))
}

/**
 * Recursive
 * TC:O(n)
 * SC:O(h)
 */
class Status(
    val numberOfTargetNodes: Int,
    val ancestor: TreeNode?
) {
    override fun toString(): String {
        return "Status(numberOfTargetNodes = $numberOfTargetNodes, ancestor = ${ancestor?.`val`}"
    }
}

fun lca(root: TreeNode?, node0: TreeNode, node1: TreeNode): TreeNode? {
    return lcaHelper(root, node0, node1).ancestor
}

fun lcaHelper(
    root: TreeNode?,
    node0: TreeNode,
    node1: TreeNode
): Status {
    if (root == null) {
        return Status(0, null)
    }
    val leftSubtreeResult = lcaHelper(root.left, node0, node1)
    if (leftSubtreeResult.numberOfTargetNodes == 2) {
        return leftSubtreeResult
    }
    val rightSubtreeResult = lcaHelper(root.right, node0, node1)
    if (rightSubtreeResult.numberOfTargetNodes == 2) {
        return rightSubtreeResult
    }
    val numberOfTargetNodes = leftSubtreeResult.numberOfTargetNodes +
            rightSubtreeResult.numberOfTargetNodes +
            (if (root == node0) 1 else 0) +
            (if (root == node1) 1 else 0)

    return Status(numberOfTargetNodes, if (numberOfTargetNodes == 2) root else null)
}
