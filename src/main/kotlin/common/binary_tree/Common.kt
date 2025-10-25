package common.binary_tree

import java.util.*
import kotlin.math.max

fun main() {
    val binaryTreeWithParent =
        getBinaryTreeWithParent(listOf(6, 271, 561, 28, 0, null, 3, null, null, null, null, 17, null))
    println(binaryTreeWithParent)
    println(getTotalNumberOfNodes(binaryTreeWithParent))
}

open class TreeNode(val `val`: Int) {
    var left: TreeNode? = null
    var right: TreeNode? = null
}

class BTreeNode(`val`: Int) : TreeNode(`val`) {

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

class BTreeNodeWithParent(`val`: Int) : TreeNode(`val`) {
    var parent: BTreeNodeWithParent? = null

    override fun toString(): String {
        val valueList = mutableListOf<Int?>()
        val queue = LinkedList<TreeNode?>()
        queue.add(this)
        while (queue.isNotEmpty()) {
            val treeNode = queue.poll()
            treeNode?.let {
                valueList.add(it.`val`)
                queue.add(it.left)
                queue.add(it.right)
            } ?: run {
                valueList.add(null)
            }
        }
        while (valueList.isNotEmpty() && valueList.last() == null) {
            valueList.removeLast()
        }
        return valueList.joinToString("->")
    }

    override fun equals(other: Any?): Boolean {
        if (other !is BTreeNodeWithParent) return false
        if (this === other) return true
        if (this.`val` != other.`val`) return false
        if (this.left != other.left) return false
        if (this.right != other.right) return false
        return this.parent == other.parent
    }
}

fun getDepthOfBinaryTree(root: TreeNode?): Int {
    if (root == null) {
        return -1
    }
    val leftSubtreeDepth = getDepthOfBinaryTree(root.left)
    val rightSubtreeDepth = getDepthOfBinaryTree(root.right)

    return max(leftSubtreeDepth, rightSubtreeDepth) + 1
}

fun getTotalNumberOfNodes(root: TreeNode?): Int {
    if (root == null) {
        return 0
    }
    val numberOfNodesInLeft = getTotalNumberOfNodes(root.left)
    val numberOfNodesINRight = getTotalNumberOfNodes(root.right)

    return numberOfNodesInLeft + numberOfNodesINRight + 1
}

fun getBinaryTree(list: List<Int?>): BTreeNode? {
    if (list.isEmpty()) {
        return null
    }
    val queue = LinkedList<BTreeNode>()
    val rootNode: BTreeNode? = list[0]?.let { BTreeNode(it) }
    rootNode?.let { queue.add(it) }
    for (i in list.indices) {
        val currentNode = queue.poll()
        if (2 * i + 1 <= list.lastIndex) {
            val node = list[2 * i + 1]?.let { BTreeNode(it) }
            currentNode.left = node
            node?.let { queue.add(it) }
        }
        if (2 * i + 2 <= list.lastIndex) {
            val node = list[2 * i + 2]?.let { BTreeNode(it) }
            currentNode?.right = node
            node?.let { queue.add(it) }
        }
    }

    return rootNode
}

fun getBinaryTreeWithParent(list: List<Int?>): BTreeNodeWithParent? {
    if (list.isEmpty()) {
        return null
    }
    val queue = LinkedList<BTreeNodeWithParent>()
    var root: BTreeNodeWithParent? = null
    list[0]?.let {
        root = BTreeNodeWithParent(it)
        queue.add(root)
    }
    var i = 0
    while (queue.isNotEmpty()) {
        val treeNode = queue.poll()
        val leftChildIndex = 2 * i + 1
        val rightChildIndex = 2 * i + 2
        if (leftChildIndex <= list.lastIndex) {
            list[leftChildIndex]?.let {
                val leftChild = BTreeNodeWithParent(it)
                treeNode.left = leftChild
                leftChild.parent = treeNode
                queue.add(leftChild)
            }
        }
        if (rightChildIndex <= list.lastIndex) {
            list[rightChildIndex]?.let {
                val rightChild = BTreeNodeWithParent(it)
                treeNode.right = rightChild
                rightChild.parent = treeNode
                queue.add(rightChild)
            }
        }
        i++
    }
    return root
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
