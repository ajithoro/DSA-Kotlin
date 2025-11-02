package leetcode.binary_tree.medium

import common.binary_tree.TreeNode
import common.binary_tree.getBinaryTree
import java.util.LinkedList

fun main() {
    val binaryTree = getBinaryTree(listOf(1, 2, 3, 4, null, null, 5))
    println(zigzagLevelOrder(binaryTree))
    println(zigzagLevelOrderIterative(binaryTree))
}

/**
 * Food for thought
 * See commented code
 */

/**
 * Recursive
 * TC: O(n)
 * SC: O(h)
 */
fun zigzagLevelOrder(root: TreeNode?): List<List<Int>> {
    val resultList: MutableList<MutableList<Int>> = mutableListOf()
    zigzagLevelOrderHelper(root, 0, true, resultList)

    return resultList
}

/**
 * Iterative
 * TC: O(n)
 * TODO(think about it)
 * SC: O(2^h) : worst case when binary tree is complete binary tree
 * O(1) when tree is skewed
 */
fun zigzagLevelOrderIterative(root: TreeNode?): List<List<Int>> {
    val resultList: MutableList<MutableList<Int>> = mutableListOf()
    if (root == null) {
        return resultList
    }
    var level = 0
    var isLTR = true
    val queue = LinkedList<MutableList<TreeNode>>()
    val list = mutableListOf<TreeNode>()
    list.add(root)
    queue.add(list)

    while (queue.isNotEmpty()) {
        val list = queue.poll()
        val levelList = mutableListOf<TreeNode>()
        while (list.isNotEmpty()) {
            val currentNode = list.removeFirst()
            if (resultList.size == level) {
                resultList.add(mutableListOf())
            }
            if (isLTR) {
                resultList[level].add(currentNode.`val`)
            } else {
                resultList[level].add(0, currentNode.`val`)
            }
            currentNode.left?.let {
                levelList.add(it)
            }
            currentNode.right?.let {
                levelList.add(it)
            }
        }
        level++
        isLTR = !isLTR
        if (levelList.isNotEmpty()) {
            queue.add(levelList)
        }
    }

    return resultList
}

fun zigzagLevelOrderHelper(root: TreeNode?, level: Int, isLTR: Boolean, resultList: MutableList<MutableList<Int>>) {
    if (root == null) {
        return
    }
    if (resultList.size == level) {
        resultList.add(mutableListOf())
    }
    if (isLTR) {
        resultList[level].add(root.`val`)
        // addLast is part of java.util.List<E>
//        resultList[level].addLast(root.`val`)
    } else {
        resultList[level].add(0, root.`val`)
        // addFirst is part of java.util.List<E>
//        resultList[level].addFirst(root.`val`)
    }
    zigzagLevelOrderHelper(root.left, level + 1, !isLTR, resultList)
    zigzagLevelOrderHelper(root.right, level + 1, !isLTR, resultList)
}

/*
fun zigzagLevelOrderHelper(root: TreeNode?, level: Int, isLTR: Boolean, resultList: MutableList<MutableList<Int>>) {
    if (root == null) {
        return
    }
    if (resultList.size == level) {
        resultList.add(mutableListOf())
    }
    resultList[level].add(root.`val`)
    if (isLTR) {
        zigzagLevelOrderHelper(root.left, level + 1, !isLTR, resultList)
        zigzagLevelOrderHelper(root.right, level + 1, !isLTR, resultList)
    } else {
        zigzagLevelOrderHelper(root.right, level + 1, !isLTR, resultList)
        zigzagLevelOrderHelper(root.left, level + 1, !isLTR, resultList)
    }
}
*/
