package byte_byte_go.`03_linked_lists`

fun main() {
    println(printLinkedList(kthLastNodeRemoval(
        createLinkedList(IntArray(10) { i -> i + 1 }),
        k = 2
    )))
    println(printLinkedList(kthLastNodeRemoval(
        createLinkedList(IntArray(10) { i -> i + 1 }),
        k = 15
    )))
    println(printLinkedList(kthLastNodeRemoval(
        createLinkedList(intArrayOf(1)),
        k = 1
    )))

}

/**
 * Brute force
 * TC: O(n^2)
 * SC: O(1)
 *
 * Optimal Solution
 * TC: O(n)
 * SC: O(1)
 */
fun kthLastNodeRemoval(head: ListNode?, k: Int): ListNode? {
    if (head == null) {
        return head
    }

    val dummyNode = ListNode(-1)
    dummyNode.next = head

    var leader: ListNode? = dummyNode
    var trailer: ListNode? = dummyNode

    for (i in 0..<k) {
        leader = leader?.next

        if (leader == null) {
            return head
        }
    }

    while (leader?.next != null) {
        leader = leader.next
        trailer = trailer?.next
    }

    trailer?.next = trailer?.next?.next

    return dummyNode.next
}
