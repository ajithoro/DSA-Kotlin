package books.elements_of_programming_interviews.binary_tree

import common.binary_tree.BTreeNodeWithSize
import common.binary_tree.getBinaryTreeWithSize

fun main() {
    TODO("Refactor this getBinaryTreeWithSize")
    val binaryTree = getBinaryTreeWithSize(listOf(6, 271, 561, 28, 0, null, 3, *List(6) { null }.toTypedArray(), 17))
    println(binaryTree)
    println(findKthNodeInBinaryTree(binaryTree, 2))
    println(findKthNodeInBinaryTree(binaryTree, 5))
}

/**
 * TC: O(n) ie inOrder walk
 *
 * Additional info:
 * Assume that each node stores the number of nodes in the subtree rooted at that node
 *
 * Hint: Use the divide and conquer principle
 *
 * Brute force:
 * The brute force approach is to perform an inorder traversal, keeping track of the number of visited nodes,
 * stopping when the node being visited is the kth node.
 *
 * TC: O(n) Consider an example, a left-skewed tree, to get the first node (k=1) we have to pass through all the nodes
 * SC: O(h)
 *
 * Improvement:
 * It does not take advantage of the information present in the node.
 * For example, if k is greater than the number of nodes in the left-subtree, the kth node cannot lie in the left-subtree
 * More precisely, if the left-subtree has L nodes, then kth node in the original tree is the (k-L)th node when we skip
 * the left-subtree. Conversely, if K<=L, the desired node lies in the left-subtree.
 *
 * TC: O(h) Since we descend the tree in each iteration
 * SC: O(1)
 */

fun findKthNodeInBinaryTree(root: BTreeNodeWithSize?, k: Int): BTreeNodeWithSize? {
    if (root == null) {
        return root
    }
    var currentNode: BTreeNodeWithSize? = root
    var currentK = k
    while (currentNode != null) {
        val leftSubtreeSize = (currentNode.left as BTreeNodeWithSize?)?.size ?: 0
        if (leftSubtreeSize + 1 < k) {
            currentNode = currentNode.right as BTreeNodeWithSize?
            currentK -= leftSubtreeSize + 1
        } else if (leftSubtreeSize + 1 == k) {
            return currentNode
        } else {
            currentNode = currentNode.left as BTreeNodeWithSize?
        }
    }

    return null
}
