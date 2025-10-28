package books.elements_of_programming_interviews.binary_tree

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree

fun main() {
    val binaryTree = getBinaryTree(listOf(314, 6, 6, 271, 561, 2, 271, 28, 0, null, 3, null, 1))
    println(hasPathSum(binaryTree, 591))
    println(hasPathSum(binaryTree, 561))
}

/**
 * Notes:
 *
 * Hint: What do you need to know about the rest of the tree when checking a specific subtree?
 *
 * Brute force: Refer (./9.5.kt)
 * TC: O(Lh)
 * SC: O(n)
 *
 * Improvement:
 * A better approach is to traverse the tree, keeping track of difference of the root-to-node path sum and
 * the target value, call this the remaining weight. As soon as we encounter a leaf and the remaining weight is equal to
 * the leaf's weight, we return true. Short circuit evaluation of the check ensures that we do not process additional
 * leaves.
 *
 * TC: O(n)
 * SC: O(h)
 */

fun hasPathSum(root: TreeNode?, remainingWeight: Int): Boolean {
    if (root == null) {
        return false
    }
    // Leaf
    if (root.left == null && root.right == null) {
        return remainingWeight == root.`val`
    }

    // Non-leaf node
    return hasPathSum(root.left, remainingWeight - root.`val`)
            || hasPathSum(root.right, remainingWeight - root.`val`)
}
