package byte_byte_go.`03_linked_lists`

fun main() {
    val lRUCache = LRUCache(2)
    lRUCache.put(1, 1) // cache is {1=1}
    println(lRUCache.toString())
    lRUCache.put(2, 2) // cache is {1=1, 2=2}
    println(lRUCache.toString())
    println(lRUCache.get(1)) // return 1
    lRUCache.put(3, 3) // LRU key was 2, evicts key 2, cache is {1=1, 3=3}
    println(lRUCache.toString())
    println(lRUCache.get(2))// returns -1 (not found)
    lRUCache.put(4, 4) // LRU key was 1, evicts key 1, cache is {4=4, 3=3}
    println(lRUCache.toString())
    println(lRUCache.get(1))// return -1 (not found)
    println(lRUCache.get(3)) // return 3
    println(lRUCache.get(4)) // return 4

}

/**
 * TC: O(1)
 * SC: O(n)
 */

class LRUCache(capacity: Int) {

    val capacity = capacity
    val hashMap = HashMap<Int, DoublyLinkedList>()
    var head: DoublyLinkedList = DoublyLinkedList(-1, -1)
    var tail: DoublyLinkedList = DoublyLinkedList(-1, -1)

    init {
        head.next = tail
        tail.prev = head
    }

    fun get(key: Int): Int {
        if (!hashMap.containsKey(key)) {
            return -1
        }
        val node = hashMap[key]
        if (node != null) {
            removeNode(node = node)
            addToTail(node = node)
            return node.value
        }

        return -1
    }

    fun put(key: Int, value: Int) {

        if (hashMap.containsKey(key)) {
            removeNode(hashMap[key]!!)
        }

        val node = DoublyLinkedList(key, value)
        hashMap[key] = node

        if (hashMap.size > capacity) {
            val lruNode = head.next
            hashMap.remove(lruNode?.key)
            if (lruNode != null) {
                removeNode(lruNode)
            }
        }
        addToTail(node = node)
    }

    fun removeNode(node: DoublyLinkedList) {
        node.prev?.next = node.next
        node.next?.prev = node.prev
    }

    fun addToTail(node: DoublyLinkedList) {
        val prevNode = tail.prev
        node.prev = prevNode
        node.next = tail
        prevNode?.next = node
        tail.prev = node
    }

    override fun toString(): String {
        var result = ""
        hashMap.entries.forEach { (k, v) -> result += "$k->${v.value}:" }
        return result
    }
}

class DoublyLinkedList(val key: Int, val value: Int) {
    var next: DoublyLinkedList? = null
    var prev: DoublyLinkedList? = null
}
