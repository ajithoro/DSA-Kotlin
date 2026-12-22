package leetcode.linked_list.medium

fun main() {
    val lRUCache = LRUCache(2)
    lRUCache.put(1, 1) // cache is {1=1}
    lRUCache.put(2, 2) // cache is {1=1, 2=2}
    lRUCache.get(1) // return 1
    lRUCache.put(3, 3) // LRU key was 2, evicts key 2, cache is {1=1, 3=3}
    lRUCache.get(2) // returns -1 (not found)
    lRUCache.put(4, 4) // LRU key was 1, evicts key 1, cache is {4=4, 3=3}
    lRUCache.get(1) // return -1 (not found)
    lRUCache.get(3) // return 3
    lRUCache.get(4) // return 4
}

/**
 * TC: O(1)
 * SC: O(n)
 */
class LRUCache(capacity: Int) {

    val capacity = capacity
    val hashMap = HashMap<Int, DoublyLinkedList>()
    var head = DoublyLinkedList(-1, -1)
    var tail = DoublyLinkedList(-1, -1)

    init {
        head.next = tail
        tail.prev = head
    }

    fun get(key: Int): Int {
        if (!hashMap.containsKey(key)) {
            return -1
        }
        hashMap[key]?.let {
            removeNode(it)
            addToTail(it)
        }

        return hashMap[key]?.value ?: -1
    }

    fun put(key: Int, value: Int) {
        if (hashMap.containsKey(key)) {
            hashMap[key]?.let { removeNode(it) }
        }

        val node = DoublyLinkedList(key, value)
        hashMap[key] = node

        if (hashMap.size > capacity) {
            val lruNode = head.next
            lruNode?.key?.let { hashMap.remove(it) }
            lruNode?.let { removeNode(it) }
        }

        addToTail(node)
    }

    fun addToTail(node: DoublyLinkedList) {
        val prevNode = tail.prev
        node.next = tail
        node.prev = prevNode
        prevNode?.next = node
        tail.prev = node
    }

    fun removeNode(node: DoublyLinkedList) {
        node.prev?.next = node.next
        node.next?.prev = node.prev
    }

}

class DoublyLinkedList(val key: Int, val value: Int) {
    var next: DoublyLinkedList? = null
    var prev: DoublyLinkedList? = null
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * var obj = LRUCache(capacity)
 * var param_1 = obj.get(key)
 * obj.put(key,value)
 */
