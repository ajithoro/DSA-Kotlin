package books.elements_of_programming_interviews.recursion

import common.binary_tree.TreeNode

fun main() {
    println(generateAllBinaryTrees(3))
}

/**
 * TODO()
 */
private fun generateAllBinaryTrees(numNodes: Int): List<TreeNode?> {
    val result: MutableList<TreeNode?> = mutableListOf()
    // Empty tree, add as a null
    if (numNodes == 0) {
        result.add(null)
    }

    for (numLeftTreeNodes in 0..<numNodes) {
        val numRightTreeNodes = numNodes - 1 - numLeftTreeNodes
        val leftSubtrees = generateAllBinaryTrees(numLeftTreeNodes)
        val rightSubtrees = generateAllBinaryTrees(numRightTreeNodes)
        // Generate all combinations of lefSubtrees and rightSubtrees.
        for (left in leftSubtrees) {
            for (right in rightSubtrees) {
                result.add(TreeNode(0, left, right))
            }
        }
    }

    return result
}
