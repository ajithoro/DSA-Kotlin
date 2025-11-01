package books.elements_of_programming_interviews.binary_tree

import common.binary_tree.BTreeNodeWithParent
import common.binary_tree.getBinaryTreeWithParent

fun main() {
    val binaryTree = getBinaryTreeWithParent(listOf(6, 271, 561, 28, 0, null, 3, *List(6) { null }.toTypedArray(), 17))
    println(inorderTraversal(binaryTree))
}

/**
 * The direct implementation of an inorder traversal using recursion has O(h) space complexity, where h is the height of
 * the tree. Recursion can be removed with an explicit stack, but the space complexity remains O(h)
 *
 * Assumption:
 * Nodes have parent fields.
 *
 * Hint:
 * How can you tell whether a node is a left child or right child of its parent?
 *
 * Improvement:
 * One way to do this traversal without recursion is to record the parent node for each node we begin a traversal from.
 * This can be done with a hash table, and entails O(n) time and space complexity for the hash table, where n is the
 * number of nodes, and h the height of the tree. The space complexity can be reduced to O(h) by evicting a node from
 * the hash table when we complete traversing the subtree rooted at it.
 *
 * For the given problem, since each node stores its parent, we do not need the hash table, which improves the space
 * complexity to O(1)
 *
 * To complete this algorithm, we need to know when to return to a parent if the just completed subtree was the parent's
 * left child (in which case we need to visit the parent and then traverse its right subtree) or a right subtree (in
 * which case we have completed traversing the parent). We achieve this by recording the subtree's root before we move
 * to the parent. We can then compare the subtree's root with the parent's left child.
 *
 * TC: O(n)
 * SC: O(1)
 *
 * P.S:
 * We could start with the left-most node, and keep calling successor. This enables us to reuse Solution [](./9.9.kt)
 */

fun inorderTraversal(root: BTreeNodeWithParent?): List<Int> {
    val resultList = mutableListOf<Int>()
    var previous: BTreeNodeWithParent? = null
    var current: BTreeNodeWithParent? = root

    while (current != null) {
        var next: BTreeNodeWithParent?
        if (current.parent == previous) {
            // We come down to current node from previous
            if (current?.left != null) { // Keep going left
                next = current.left as BTreeNodeWithParent?
            } else {
                resultList.add(current.`val`)
                // Done with left, so go right if right is not empty.
                // Otherwise, go up
                next = (if (current?.right != null) current.right else current?.parent) as BTreeNodeWithParent?
            }
        } else if (current.left == previous) {
            resultList.add(current.`val`)
            // Done with left, so go right if right is not empty.
            // Otherwise, go up
            next = (if (current?.right != null) current.right else current?.parent) as BTreeNodeWithParent?
        } else { // Done with both children, so move up
            next = current.parent
        }

        previous = current
        current = next
    }

    return resultList
}
/*
fun inorderTraversal(root: BTreeNodeWithParent?): List<Int> {
    val resultList = mutableListOf<Int>()
    var previous: BTreeNodeWithParent? = null
    var current: BTreeNodeWithParent? = root

    while (current != null) {
        var next: BTreeNodeWithParent?
        if (current.parent == previous) {
            // We come down to current node from previous
            while (current?.left != null) { // Keep going left
                current = current.left as BTreeNodeWithParent?
            }
            next = (if (current?.right != null) current.right else current?.parent) as BTreeNodeWithParent?
        } else if (current.left == previous) {
            resultList.add(current.`val`)
            // Done with left, so go right if right is not empty.
            // Otherwise, go up
            next = (if (current?.right != null) current.right else current?.parent) as BTreeNodeWithParent?
        } else {
            next = current?.parent
        }

        previous = current
        current = next
    }
    return resultList
}
*/
