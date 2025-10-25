package common.binary_tree

import java.util.LinkedList

fun main() {
    val binaryTree0 = getBinaryTree(listOf(1, 2, 3, 4, 5, 6, 7))
    val binaryTree1 = getBinaryTree(listOf(1, 2, 3, 4, 5, 6, 7))
    val node0InBinaryTree0= searchKeyInBinaryTree(binaryTree0, 3)
    val node1InBinaryTree0= searchKeyInBinaryTree(binaryTree0, 4)

    val node0InBinaryTree1= searchKeyInBinaryTree(binaryTree1, 3)
    println(node0InBinaryTree0 == node1InBinaryTree0) // should print false
    println(node0InBinaryTree0 == node0InBinaryTree1) // should print false? : structural equality, its structurally equal
}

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

    override fun equals(other: Any?): Boolean {
        if (other !is TreeNode) return false
        if (this === other) return true
        if (this.`val` != other.`val`) return false
        if (this.left != other.left) return false
        return this.right == other.right
    }
}

fun getBinaryTree(list: List<Int?>): TreeNode? {
    if (list.isEmpty()) {
        return null
    }
    val queue = LinkedList<TreeNode>()
    val rootNode: TreeNode? = list[0]?.let { TreeNode(it) }
    rootNode?.let { queue.add(it) }
    for (i in list.indices) {
        val currentNode = queue.poll()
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

fun searchKeyInBinaryTree(root: TreeNode?, key: Int): TreeNode? {
    if (root == null) {
        return root
    }
    val queue = LinkedList<TreeNode>()
    queue.add(root)

    while (queue.isNotEmpty()) {
        val node = queue.poll()
        if (node.`val` == key) {
            return node
        }
        node.left?.let {
            queue.add(it)
        }
        node.right?.let {
            queue.add(it)
        }
    }
    return null
}
