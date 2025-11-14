package books.elements_of_programming_interviews.binary_search_tree

import common.binary_tree.TreeNode

fun main() {
    println(rebuildBSTFromPreorder(listOf(5, 1, 2, 3, 4) + listOf(6, 7, 8)))
    println(rebuildBSTFromPreorderII(listOf(5, 1, 2, 3, 4) + listOf(6, 7, 8)))
}

/**
 * Given the sequence of nodes that an inorder traversal sequence visits and either of the other two traversal sequences,
 * there exists a unique binary tree that yields those sequences.
 * Here we study if it is possible to reconstruct the tree with less traversal information when the tree is known to be
 * a BST. It is critical that the elements stored in the tree to be unique. If the elements are not distinct then we
 * cannot always identity from the sequences that some of the equal elements are in left subtree or right subtree.
 *
 * BST can be created from distinct elements with preorder or postorder traversal data but not possible with inorder
 * traversal data.
 */

/**
 * The worst-case input for this algorithm is the pre-order sequence corresponding to a left-skewed tree. The worst-case
 * time complexity satisfies the recurrence W(n) = W(n-1) + O(n), which solves to O(n^2). The best-case input is a
 * sequence corresponding to a right-skewed tree, and the corresponding time complexity is O(n). When the sequence
 * corresponds to a balanced BST, the time complexity is given by B(n) = 2B(n/2) + O(n), which solves to O(nlog(n))
 *
 */
private fun rebuildBSTFromPreorder(preorder: List<Int>): TreeNode? {
    return rebuildBSTFromPreorderHelper(preorder, 0, preorder.size)
}

// Builds a BST from preorder.subList(start, end)
private fun rebuildBSTFromPreorderHelper(
    preorder: List<Int>,
    start: Int,
    end: Int
): TreeNode? {
    if (start >= end) {
        return null
    }
    var transitionPoint = start + 1
    while (transitionPoint < end && preorder[transitionPoint] < preorder[start]) {
        transitionPoint++
    }
    val leftSubtree = rebuildBSTFromPreorderHelper(preorder, start + 1, transitionPoint)
    val rightSubtree = rebuildBSTFromPreorderHelper(preorder, transitionPoint, end)
    return TreeNode(preorder[start], leftSubtree, rightSubtree)
}

/**
 * The implementation above potentially iterates over nodes multiple times, which is wasteful. A better approach is to
 * reconstruct the left subtree in the same iteration as identifying the nodes which lie in it.
 * The intuition is that we do not want to iterate from first entry after the root to the last entry smaller than the
 * root, only to go back and partially repeat this process for the root's left subtree. We can avoid repeated passes over
 * nodes by including the range of keys we want to reconstruct the subtrees over.
 *
 * TC: O(n) worst-case, since it performs a constant amount of work per node.
 * TODO() : do the same for postorder
 */

private var rootIndex = 0
private fun rebuildBSTFromPreorderII(preorder: List<Int>): TreeNode? {
    rootIndex = 0
    return rebuildBSTFromPreorderIIOnValueRange(preorder, Int.MIN_VALUE, Int.MAX_VALUE)
}

// Builds a BST on the subtree rooted at rootIndex from preorderSequences on keys in (lowerBound, upperBound)
private fun rebuildBSTFromPreorderIIOnValueRange(
    preorder: List<Int>,
    lowerBound: Int,
    upperBound: Int
): TreeNode? {
    if (rootIndex == preorder.size) {
        return null
    }

    val rootValue = preorder[rootIndex]

    if (rootValue !in lowerBound..upperBound) {
        return null
    }
    rootIndex++
    // Note that rebuildBSTFromPreorderIIOnValueRange updates rootIndex. So the order of following two calls are critical.
    val leftSubtree = rebuildBSTFromPreorderIIOnValueRange(preorder, lowerBound, rootValue)
    val rightSubtree = rebuildBSTFromPreorderIIOnValueRange(preorder, rootValue, upperBound)

    return TreeNode(rootValue, leftSubtree, rightSubtree)
}
