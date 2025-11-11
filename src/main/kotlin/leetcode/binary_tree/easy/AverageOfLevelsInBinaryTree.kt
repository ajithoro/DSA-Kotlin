package leetcode.binary_tree.easy

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree

fun main() {
    val binaryTree = getBinaryTree(listOf(Int.MAX_VALUE, Int.MAX_VALUE, Int.MAX_VALUE))
    println(binaryTree)
    val averageOfLevels = averageOfLevels(binaryTree)
    averageOfLevels.forEach(::println)
}

private fun averageOfLevels(root: TreeNode?): DoubleArray {
    val levelNodes: MutableList<MutableList<Int>> = mutableListOf()
    averageOfLevelsHelper(root, 0, levelNodes)
    val result = levelNodes.map { it -> it.map { it.toDouble() } }.map { it.sum() / it.size }.toDoubleArray()

    return result
}

private fun averageOfLevelsHelper(root: TreeNode?, level: Int, levelNodesList: MutableList<MutableList<Int>>) {
    if (root == null) {
        return
    }
    if (levelNodesList.size == level) {
        levelNodesList.add(mutableListOf())
    }
    levelNodesList[level].add(root.`val`)
    averageOfLevelsHelper(root.left, level + 1, levelNodesList)
    averageOfLevelsHelper(root.right, level + 1, levelNodesList)
}
