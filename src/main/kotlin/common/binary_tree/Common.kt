package org.horo.common.binary_tree

import java.util.LinkedList

class TreeNode(var `val`: Int) {
    var left: TreeNode? = null
    var right: TreeNode? = null

    override fun toString(): String {
        val queue = LinkedList<TreeNode?>()
        queue.add(this)
        val stringBuilder = StringBuilder()
        while (queue.isNotEmpty()) {
            val treeNode = queue.poll()
            if (treeNode?.left != null || treeNode?.right != null) {
                queue.add(treeNode.left)
                queue.add(treeNode.right)
            } else if (queue.peek()?.left != null || queue.peek()?.right != null) {
                queue.add(null)
                queue.add(null)
            }
            stringBuilder.append(if (queue.isNotEmpty()) "${treeNode?.`val`}, " else "${treeNode?.`val`}")
        }
        return stringBuilder.toString()
    }
}

fun getBinaryTree(list: List<Int?>): TreeNode? {
    if (list.isEmpty()) {
        return null
    }
    val queue = LinkedList<TreeNode>()
    var rootNode: TreeNode? = list[0]?.let { TreeNode(it) }
    rootNode?.let { queue.add(it) }
    for (i in list.indices) {
        var currentNode = queue.poll()
        if (2 * i + 1 <= list.lastIndex) {
            val node = list[2 * i + 1]?.let { TreeNode(it) }
            currentNode.left = node
            node?.let { queue.add(it) }
        }
        if (2 * i + 2 <= list.lastIndex) {
            val node = list[2 * i + 2]?.let { TreeNode(it) }
            currentNode?.right = node
            node?.let { queue.add(it) }
        }
    }

    return rootNode
}
