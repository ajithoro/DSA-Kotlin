package org.example.binary_tree.inorder_traversal

import kotlin.math.max

fun main() {
    val binaryTree = getBinaryTree(listOf(3, 9, 20, null, null, 15, 7))
    binaryTree.toString()
    println(maxDepth(binaryTree))
}

fun maxDepth(root: TreeNode?): Int {
    if (root == null) {
        return 0
    }

    return max(maxDepth(root.left), maxDepth(root.right)) + 1
}
