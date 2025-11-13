package leetcode.binary_tree.medium

import common.binary_tree.TreeNode
import java.util.LinkedList

fun main() {

}

/**
 * Iterative
 */

private fun largestValues(root: TreeNode?): List<Int> {
    val listOfLevelNodes = largestValuesHelper(root)
    return listOfLevelNodes.map {it -> it.max()}
}

private fun largestValuesHelper(root: TreeNode?): List<List<Int>> {
    if (root == null) {
        return emptyList()
    }
    val queue = LinkedList<TreeNode>()
    queue.add(root)
    val resultList = mutableListOf<MutableList<Int>>()
    var level = 0
    while(queue.isNotEmpty()) {
        val tempQueue = LinkedList<TreeNode>()
        tempQueue.addAll(queue)
        queue.clear()

        resultList.add(mutableListOf())

        while(tempQueue.isNotEmpty()) {
            val currentNode = tempQueue.poll()
            resultList[level].add(currentNode.`val`)
            currentNode.left?.let {
                queue.add(it)
            }
            currentNode.right?.let {
                queue.add(it)
            }
        }

        level++

    }

    return resultList
}
