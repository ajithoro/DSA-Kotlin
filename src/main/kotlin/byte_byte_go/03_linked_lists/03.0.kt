package byte_byte_go.`03_linked_lists`

fun main() {
    val emptyArray = intArrayOf()
    println(printLinkedList(createLinkedList(emptyArray)))
    val array = IntArray(10) { i -> i+1 }
    println(printLinkedList(createLinkedList(array)))
}

class ListNode(var `val`: Int) {
    var next: ListNode? = null
}

fun createLinkedList(nums: IntArray): ListNode? {
    var head: ListNode? = null
    var currentNode: ListNode? = null

    for (num in nums) {
        if (currentNode == null) {
            head = ListNode(num)
            currentNode = head
        } else {
            currentNode.next = ListNode(num)
            currentNode = currentNode.next
        }
    }

    return head
}

fun printLinkedList(head: ListNode?): String {
    if (head == null) {
        return "null"
    }
    var currentNode = head
    val result = mutableListOf<Int>()
    while (currentNode != null) {
        result.add(currentNode.`val`)
        currentNode = currentNode.next
    }

    return result.joinToString("->")
}
