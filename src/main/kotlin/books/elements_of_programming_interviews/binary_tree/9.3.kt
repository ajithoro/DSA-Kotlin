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
 * Hint: When is the root the LCA?
 *
 * A brute force approach is to see if the nodes are in different immediate subtrees of the root, or if one of the nodes
 * is the root. In this case, the root must be the LCA. If both nodes are in the left subtree of the root, or the right
 * subtree of the root, we recurse on that subtree. The TC is O(n^2), where n is the number of nodes. The worst-case is
 * a skewed tree with the two nodes at the bottom of the tree.
 *
 * The insight to a better TC is that we do not need to perform multiple passes. If the two nodes are in a subtree, we
 * can compute the LCA directly, instead of simply returning a Boolean indicating that nodes are in that subtree. The
 * program below returns an object with two fields, the first is an integer indicating how many of the two nodes were
 * present in that subtree, and the second is their LCA, if both nodes were present.
 *
 * This algo is structurally similar to a recursive post-order traversal, and the complexities are the same.
 *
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
