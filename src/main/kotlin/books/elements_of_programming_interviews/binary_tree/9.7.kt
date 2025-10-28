package books.elements_of_programming_interviews.binary_tree

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree
import java.util.*

fun main() {
    val binaryTree = getBinaryTree(listOf(6, 271, 561, 28, 0, null, 3, *List(6) { null }.toTypedArray(), 17))
    println(inOrderTraversal(binaryTree))
}

/**
 * Hint: Simulate the function call stack
 *
 * When a node is first discovered, we say it is in process. After its left subtree is traversed, we can add the node
 * to the result, now we have finished processing it. Since we process every node's entire subtree before we can add
 * it to the result, i.e., in LIFO order. Therefore, it is natural to use a stack to store nodes being processed. It
 * is convenient to store a boolean value for each node that indicates whether we have begun processing its children
 *
 * Note: The stack order is bottom-to-top from left-to-right
 *
 * TC: O(n)
 * SC: O(h)
 */
class NodeAndState(val node: TreeNode, var isLeftSubtreeTraversed: Boolean)

fun inOrderTraversal(root: TreeNode?): List<Int> {
    val resultList = mutableListOf<Int>()
    if (root == null) {
        return resultList
    }

    val stack = Stack<NodeAndState>()
    stack.push(NodeAndState(root, false))

    while (stack.isNotEmpty()) {
        val currentNode = stack.pop()
        if (currentNode.isLeftSubtreeTraversed) {
            resultList.add(currentNode.node.`val`)
        } else {
            currentNode.node.right?.let {
                stack.push(NodeAndState(it, false))
            }

            currentNode.isLeftSubtreeTraversed = true
            stack.push(currentNode)

            currentNode.node.left?.let {
                stack.push(NodeAndState(it, false))
            }
        }
    }

    return resultList
}
