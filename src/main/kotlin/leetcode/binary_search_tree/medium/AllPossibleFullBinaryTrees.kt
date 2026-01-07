package leetcode.binary_search_tree.medium

import common.binary_tree.TreeNode

fun main() {

}

/**
 * TODO(Revisit this to reduce TC)
 */
private fun allPossibleFBT(n: Int): List<TreeNode?> {
    val result: MutableList<TreeNode?> = mutableListOf()
    if (n == 0) {
        result.add(null)
    }
    for (numOfLeftNodes in 0..<n) {
        if (numOfLeftNodes != 0 && (numOfLeftNodes % 2) == 0) {
            continue
        }
        val numOfRightNodes = n - 1 - numOfLeftNodes
        val leftSubtrees = allPossibleFBT(numOfLeftNodes)
        val rightSubtrees = allPossibleFBT(numOfRightNodes)

        for (left in leftSubtrees) {
            for (right in rightSubtrees) {
                val treeNode = TreeNode(0)
                treeNode.left = left
                treeNode.right = right
                if (isFBT(treeNode)) {
                    result.add(treeNode)
                }
            }
        }
    }

    return result
}

private fun isFBT(root: TreeNode?): Boolean {
    if (root == null) {
        return true
    }
    if (root.left == null && root.right == null) {
        return true
    }
    if (root.left != null && root.right != null) {
        return isFBT(root.left) && isFBT(root.right)
    }

    return false
}
