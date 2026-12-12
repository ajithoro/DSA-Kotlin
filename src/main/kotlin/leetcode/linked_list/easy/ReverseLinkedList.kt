package leetcode.linked_list.easy

import byte_byte_go.`03_linked_lists`.ListNode

fun main() {

}

fun reverseList(head: ListNode?): ListNode? {
    if (head?.next == null) {
        return head
    }
    val newHead = reverseList(head.next)
    head.next?.next = head
    head.next = null

    return newHead
}

fun reverseListIterative(head: ListNode?): ListNode? {
    if (head?.next == null) {
        return head
    }
    var prevNode: ListNode? = null
    var currentNode = head
    var nextNode = currentNode.next

    while (currentNode != null) {
        currentNode.next = prevNode

        prevNode = currentNode
        currentNode = nextNode
        nextNode = currentNode?.next
    }

    return prevNode
}
