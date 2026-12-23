package leetcode.linked_list.easy

import byte_byte_go.`03_linked_lists`.ListNode
import byte_byte_go.`03_linked_lists`.createLinkedList
import byte_byte_go.`03_linked_lists`.printLinkedList

fun main() {
    val palindromicLinkedList1 = createLinkedList(intArrayOf(1, 2, 3, 4, 3, 2, 1))
    val palindromicLinkedList2 = createLinkedList(intArrayOf(1, 2, 3, 3, 2, 1))
    printLinkedList(middleNode(palindromicLinkedList1))
    printLinkedList(middleNode(palindromicLinkedList2))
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
