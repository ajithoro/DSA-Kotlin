package byte_byte_go.`03_linked_lists`

fun main() {
    println(printLinkedList(
        reverseLinkedListIterative(createLinkedList(
            IntArray(10) { i -> (i + 1)}))))
    println(printLinkedList(
        reverseLinkedListIterative(createLinkedList(
            intArrayOf()))))
    println(printLinkedList(
        reverseLinkedListRecursive(createLinkedList(
            IntArray(10) { i -> (i + 1)}))))
    println(printLinkedList(
        reverseLinkedListRecursive(createLinkedList(
            intArrayOf()))))
}

/**
 * Iterative
 * TC: O(n)
 * SC: O(1)
 */
fun reverseLinkedListIterative(head: ListNode?): ListNode? {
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

/**
 * Recursive solution
 * TC: O(n)
 * SC: O(n)
 */
fun reverseLinkedListRecursive(head: ListNode?): ListNode? {
    if (head?.next == null) {
        return head
    }
    val newHead = reverseLinkedListRecursive(head.next)
    head.next?.next = head
    head.next = null

    return newHead
}
