package org.example.binary_tree.inorder_traversal

import java.util.LinkedList

class TreeNode(var `val`: Int) {
    var left: TreeNode? = null
    var right: TreeNode? = null
}

fun getBinaryTree(list: List<Int?>): TreeNode? {
    if (list.isEmpty()) {
        return null
    }
    val nodeList = mutableListOf<TreeNode?>()
    var node: TreeNode? = list[0]?.let { TreeNode(it) }
    nodeList.add(node)
    for (i in list.indices) {
        var current: TreeNode? = nodeList[i]
        if (2 * i + 1 <= list.lastIndex) {
            val node = list[2 * i + 1]?.let { TreeNode(it) }
            current?.left = node
            nodeList.add(node)
        }
        if (2 * i + 2 <= list.lastIndex) {
            val node = list[2 * i + 2]?.let { TreeNode(it) }
            current?.right = node
            nodeList.add(node)
        }
    }
    return nodeList[0]
}

fun TreeNode?.toString() {
    if (this == null) {
        println(null)
    }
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
    println(stringBuilder.toString())
}
