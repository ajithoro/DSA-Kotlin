package org.horo.books.elements_of_programming_interviews.binary_search_trees

fun main() {
    println(getBst(emptyList()).toString())
    println(getBst(listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)).toString())
}

class BstNode(val `val`: Int) {
    var left: BstNode? = null
    var right: BstNode? = null
}

fun getBst(list: List<Int>): BstNode? {
    if (list.isEmpty()) {
        return null
    }
    val root = BstNode(list[0])
    val queue = ArrayDeque<BstNode>()
    queue.addLast(root)

    for (i in list.indices) {
        val currentNode = queue[i]
        if (2 * i + 1 <= list.lastIndex) {
            val leftNode = BstNode(list[2 * i + 1])
            currentNode.left = leftNode
            queue.addLast(leftNode)
        }
        if (2 * i + 2 <= list.lastIndex) {
            val rightNode = BstNode(list[2 * i + 2])
            currentNode.right = rightNode
            queue.addLast(rightNode)
        }
    }
    return root
}

fun BstNode?.toString(): String {
    if (this == null) {
        return "null"
    }
    val queue = ArrayDeque<BstNode>()
    queue.addLast(this)
    val result = mutableListOf<Int>()
    while (queue.isNotEmpty()) {
        val node = queue.removeFirst()
        result.add(node.`val`)
        node.left?.let { queue.addLast(it) }
        node.right?.let { queue.addLast(it) }
    }
    return result.joinToString("->")
}
