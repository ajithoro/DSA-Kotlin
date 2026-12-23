package byte_byte_go.`03_linked_lists`

fun main() {
    val palindromicLinkedList1 = createLinkedList(intArrayOf(1, 2, 3, 4, 3, 2, 1))
    val palindromicLinkedList2 = createLinkedList(intArrayOf(1, 2, 3, 3, 2, 1))
    val palindromicLinkedList3 = createLinkedList(intArrayOf(1, 2, 3, 3, 9, 1))
    println(palindromicLinkedList(palindromicLinkedList1))
    println(palindromicLinkedList(palindromicLinkedList2))
    println(palindromicLinkedList(palindromicLinkedList3))
}

/**
 * TC: O(n)
 * SC: O(1)
 */
fun palindromicLinkedList(head: ListNode?): Boolean {
    if (head == null) {
        return true
    }

    val midNode = middleNode(head)
    val secondHead = reverseList(midNode)

    var ptr1 = head
    var ptr2 = secondHead

    while(ptr2 != null) {
        if (ptr1?.`val` != ptr2.`val`) {
            return false
        }
        ptr1 = ptr1.next
        ptr2 = ptr2.next
    }

    return true
}


fun reverseList(head: ListNode?): ListNode? {
    var prevNode: ListNode? = null
    var currNode: ListNode? = head

    while (currNode != null) {
        val nextNode = currNode.next
        currNode.next = prevNode
        prevNode = currNode
        currNode = nextNode
    }

    return prevNode
}


fun middleNode(head: ListNode?): ListNode? {
    var fast = head
    var slow = head

    while(fast?.next != null) {
        slow = slow?.next
        fast = fast.next?.next
    }

    return slow
}
