package org.horo.common.binary_search_trees

class BstNode(val `val`: Int) {
    var left: BstNode? = null
    var right: BstNode? = null

    override fun toString(): String {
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
}
