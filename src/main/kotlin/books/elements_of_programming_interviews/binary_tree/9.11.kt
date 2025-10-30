package books.elements_of_programming_interviews.binary_tree

import common.binary_tree.TreeNode

fun main() {
    val preorder = listOf(1, 2, 4, 5, 7, 3, 6, 8, 9)
    val inorder = listOf(4, 2, 7, 5, 1, 3, 6, 9, 8)
    println(binaryTreeFromPreorderInorder(preorder, inorder))
}

/**
 * Notes:
 * Many different binary tree yields the same sequence of keys in an inorder, preorder, or postorder traversal. However,
 * given an inorder traversal and one of any two other traversal orders of a binary tree, there exists a unique binary
 * tree that yields those orders, assuming each node holds a distinct key.
 *
 * Hint: Focus on the root
 *
 * Assumption: Each node hods a distinct key.
 *
 * Brute force:
 * Brute force approach is to enumerate every binary tree on the inorder traversal sequence, and check if the preorder
 * sequence from the that tree is the given one.
 *
 * TC: The complexity is enormous
 *
 * Improvement:
 * Insight: The preorder sequence gives us the key of the root node, it is the first node in the sequence. This in turn
 * allows us to split the inorder sequence into an inorder sequence for the left subtree, followed by the root, followed
 * by the right subtree.
 * We can use the left subtree inorder sequence to compute the preorder sequence for the left subtree from the preorder
 * sequence for the entire tree. A preorder traversal sequence consists of the root, followed by the preorder traversal
 * sequence of the left subtree, followed by the preorder traversal sequence of the right subtree.
 * We know the number k of nodes in the left subtree from the location of the root in the inorder traversal sequence.
 * Therefor, the subsequence of k nodes after root in the preorder traversal sequence is the preorder traversal sequence
 * for the left subtree.
 * Implemented naively, the above algorithm has a time complexity of O(n^2). The worst-case corresponds to a skewed tree.
 * Finding the root within the inorder sequence takes time O(n). We can improve the time complexity by initially building
 * a hash table from keys to their positions in the inorder sequence.
 *
 * TC: O(n), and also building the hash table takes O(n) time and the recursive construction spends O(1) time per node.
 * SC: O(n+h) -> (n) the size of the hash table plus maximum depth of the function call stack.
 */

fun binaryTreeFromPreorderInorder(preorder: List<Int>, inorder: List<Int>): TreeNode? {
    if (preorder.isEmpty()) {
        return null
    }
    val nodeToInorderIndexMap = inorder.mapIndexed { index, item -> item to index }.toMap()
    return binaryTreeFromPreorderInorderHelper(
        preorder, 0, preorder.size, 0,
        inorder.size, nodeToInorderIndexMap
    )
}

fun binaryTreeFromPreorderInorderHelper(
    preorder: List<Int>, preorderStart: Int, preorderEnd: Int,
    inorderStart: Int, inorderEnd: Int, nodeToInorderIndex: Map<Int, Int>
): TreeNode? {
    if (preorderEnd <= preorderStart || inorderEnd <= inorderStart) {
        return null
    }
    val rootInorderIndex = nodeToInorderIndex[preorder[preorderStart]] ?: 0
    val leftSubtreeSize = rootInorderIndex - inorderStart

    return TreeNode(
        preorder[preorderStart],
        left = binaryTreeFromPreorderInorderHelper(
            preorder = preorder,
            preorderStart = preorderStart + 1,
            preorderEnd = preorderStart + 1 + leftSubtreeSize,
            inorderStart = inorderStart,
            inorderEnd = rootInorderIndex,
            nodeToInorderIndex = nodeToInorderIndex
        ),
        right = binaryTreeFromPreorderInorderHelper(
            preorder = preorder,
            preorderStart = preorderStart + 1 + leftSubtreeSize,
            preorderEnd = preorderEnd,
            inorderStart = rootInorderIndex + 1,
            inorderEnd = inorderEnd,
            nodeToInorderIndex = nodeToInorderIndex
        )
    )
}
