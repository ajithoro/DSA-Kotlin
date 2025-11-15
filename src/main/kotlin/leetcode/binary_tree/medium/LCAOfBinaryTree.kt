package leetcode.binary_tree.medium

import common.binary_tree.TreeNode

fun main() {

}

private class Status(val numberOfTargetNodes: Int, val ancestor: TreeNode?)

private fun lowestCommonAncestor(root: TreeNode?, p: TreeNode?, q: TreeNode?): TreeNode? {
    if (p == null || q == null) {
        return null
    }
    return lowestCommonAncestorHelper(root, p, q).ancestor
}

private fun lowestCommonAncestorHelper(root: TreeNode?, p: TreeNode, q: TreeNode): Status {
    if (root == null) {
        return Status(0, null)
    }
    val leftSubtreeStatus = lowestCommonAncestorHelper(root.left, p, q)
    if (leftSubtreeStatus.numberOfTargetNodes == 2) {
        return leftSubtreeStatus
    }
    val rightSubtreeStatus = lowestCommonAncestorHelper(root.right, p, q)
    if (rightSubtreeStatus.numberOfTargetNodes == 2) {
        return rightSubtreeStatus
    }
    val numberOfTargetNodes = leftSubtreeStatus.numberOfTargetNodes +
            rightSubtreeStatus.numberOfTargetNodes +
            if (root == p) 1 else 0 +
                    if (root == q) 1 else 0

    return Status(numberOfTargetNodes, if (numberOfTargetNodes == 2) root else null)
}
