package books.elements_of_programming_interviews.binary_tree

import common.binary_tree.BTreeNodeWithParent
import common.binary_tree.getBinaryTreeWithParent
import common.binary_tree.searchKeyInBinaryTree
import kotlin.math.abs

fun main() {
    val binaryTreeWithParent = getBinaryTreeWithParent(listOf(6, 271, 561, 28, 0, null, 3, null, null, null, null, 17, null))
    val node0 = searchKeyInBinaryTree(binaryTreeWithParent, 17) as BTreeNodeWithParent
    val node1 = searchKeyInBinaryTree(binaryTreeWithParent, 561) as BTreeNodeWithParent
    println(node0)
    println(node1)
    println(lcaWithParentNodes(binaryTreeWithParent, node0, node1))
}

/**
 * TC: O(h)
 * SC: O(1)
 */
fun lcaWithParentNodes(root: BTreeNodeWithParent?, node0: BTreeNodeWithParent, node1: BTreeNodeWithParent): BTreeNodeWithParent? {
    if (root == null) {
        return null
    }
    val depth0 = getDepth(node0)
    val depth1 = getDepth(node1)

    var depthDiff = abs(depth0 - depth1)
    var currentNode0: BTreeNodeWithParent? = node0
    var currentNode1: BTreeNodeWithParent? = node1

    if (depth1 > depth0) {
        currentNode0 = currentNode1.also { currentNode1 = currentNode0 }
    }

    while (depthDiff-- > 0) {
        currentNode0 = currentNode0?.parent
    }

    while (currentNode0 != currentNode1) {
        currentNode0 = currentNode0?.parent
        currentNode1 = currentNode1?.parent
    }

    return currentNode0
}

fun getDepth(root: BTreeNodeWithParent?): Int {
    if (root == null) {
        return -1
    }
    var currentNode: BTreeNodeWithParent? = root
    var depth = 0
    while (currentNode?.parent != null) {
        depth++
        currentNode = currentNode.parent
    }
    return depth
}
