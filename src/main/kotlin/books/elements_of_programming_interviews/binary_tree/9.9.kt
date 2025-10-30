package books.elements_of_programming_interviews.binary_tree

import common.binary_tree.BTreeNodeWithParent
import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTreeWithParent
import common.binary_tree.searchKeyInBinaryTree

fun main() {
    val binaryTree = getBinaryTreeWithParent(listOf(6, 271, 561, 28, 0, null, 3, *List(6) { null }.toTypedArray(), 17))
    val key3 = searchKeyInBinaryTree(binaryTree, 3)
    val key28 = searchKeyInBinaryTree(binaryTree, 28)
    val key0 = searchKeyInBinaryTree(binaryTree, 0)
    println(findSuccessor(key3 as BTreeNodeWithParent))
    println(findSuccessor(key28 as BTreeNodeWithParent))
    println(findSuccessor(key0 as BTreeNodeWithParent))
}

/**
 * Notes:
 * The successor of a node in a binary tree that appears immediately after the given node in an inorder traversal.
 *
 * Assumptions:
 * Each node stores its parent
 *
 * Hint:
 * Study the node's right subtree. What if the node does not have right subtree?
 *
 * Brute force:
 * to perform the inorder walk, stopping immediately at the first node to be visited after the given node.
 * TC: O(n)
 *
 * Improvement:
 * Observe that if the given node has a nonempty right subtree, its successor must lie in that subtree, and rest of the
 * nodes are immaterial. Furthermore, when a node has a nonempty right subtree, its successor is the first node visited
 * when performing an inorder traversal on that subtree. This node is the left-most node in that subtree, and can be
 * computed by following left children exclusively, stopping when there is no left child to continue from.
 * The challenge comes when the given node does not have a right subtree. If the node is its parent's left child, the
 * parent will be the next node we visit, and hence is its successor. If the node is its parent's right child then we
 * have already visited the parent. We can determine the next visited node by iteratively following parents, stopping
 * when we move up from left child.
 * Note that we may reach the root without ever moving up from left child. This happens when the given node is the
 * last node visited in an inorder traversal, and hence has no successor,
 *
 * TC: (h) Since the number of edges followed cannot be more than the tree height
 */
fun findSuccessor(node: BTreeNodeWithParent): TreeNode? {
    var currentNode: BTreeNodeWithParent? = node
    if (currentNode?.right != null) {
        // Find the left-most element in the node's right subtree
        currentNode = currentNode.right as BTreeNodeWithParent?
        while (currentNode?.left != null) {
            currentNode = currentNode.left as BTreeNodeWithParent?
        }

        return currentNode
    }
    // Find the closest ancestor whose left subtree contains node
    while (currentNode?.parent != null && currentNode.parent?.right == currentNode) {
        currentNode = currentNode.parent
    }
    // A return value of null means node does not have successor, i.e., it is the rightmost node in the tree.
    return currentNode?.parent
}
