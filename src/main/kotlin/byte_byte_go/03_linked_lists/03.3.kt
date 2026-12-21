package byte_byte_go.`03_linked_lists`

fun main() {
    val pair = createLinkedListIntersection(IntArray(15) {
        i -> i+1
    }, IntArray(5) { i-> i+1 })
    printLinkedList(pair?.first)
    printLinkedList(pair?.second)

    printLinkedList(linkedListIntersection(pair?.first, pair?.second))
}

fun linkedListIntersection(headA: ListNode?, headB: ListNode?): ListNode? {
    var pointerA = headA
    var pointerB = headB

    while (pointerA != pointerB) {
        pointerA = if (pointerA?.next != null) pointerA.next else headB
        pointerB = if (pointerB?.next != null) pointerB.next else headA
    }

    return pointerA
}
