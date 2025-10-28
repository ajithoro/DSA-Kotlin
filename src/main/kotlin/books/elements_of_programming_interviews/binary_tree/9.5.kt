package books.elements_of_programming_interviews.binary_tree

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree

fun main() {
    val binaryTree = getBinaryTree(listOf(1,0,1,0,1,0,0))
    println(sumRootToLeaf(binaryTree))
}

/**
 * Notes:
 *
 * Hint: Think of an appropriate traversal
 *
 * Brute force:
 * We compute the leaves and store child-parent mapping in a hash table via inorder walk. Afterwards
 * we traverse from each of the leaves to the root using the child-parent map. Each root-to-leaf path yields a binary
 * integer with the leaf's bit being the LSB. We sum these integers to obtain the result.
 *
 * TC: O(Lh) where L is number of root-to-leaf paths (which equals the number of leaves) and h is the tree height
 * SC: O(n) SC is dominated by hash table when n is number of nodes
 *
 * Improvement:
 * The insight to improving complexity is to recognize that paths share nodes and that it is not necessary to repeat
 * computations across the shared nodes. To compute the integer for the path from root to any node, we take the integer
 * for the node's parent, double it, and add the bit at that node.
 * Therefore, we can compute the sum of all root to leaf node as follows. Each time we visit a node, we compute the
 * integer it encodes using the number for its parent. If the node is leaf we return its integer. If it is not a leaf,
 * we return the sum of the results from its left and right children
 *
 * TC: O(n)
 * SC: O(h)
 */

fun sumRootToLeaf(root: TreeNode?): Int {
    return sumRootToLeafHelper(root, 0)
}

fun sumRootToLeafHelper(root: TreeNode?, partialPathSum: Int): Int {
    if (root == null) {
        return 0
    }

    val sum = partialPathSum * 2 + root.`val`
    // Leaf node
    if (root.left == null && root.right == null) {
        return sum
    }

    // Non leaf node
    return sumRootToLeafHelper(root.left, sum) + sumRootToLeafHelper(root.right, sum)
}
