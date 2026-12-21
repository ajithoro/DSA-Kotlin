package byte_byte_go.`03_linked_lists`

import kotlin.math.max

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

    println(result.joinToString("->"))
    return result.joinToString("->")
}

fun createLinkedListIntersection(nums1: IntArray, nums2: IntArray): Pair<ListNode?, ListNode?>? {
    if (nums1.isEmpty() || nums2.isEmpty()) {
        return null
    }
    val longArray = if (nums1.size > nums2.size) nums1 else nums2
    val shortArray = if (nums1.size > nums2.size) nums2 else nums1

    val maxSize = max(nums1.size, nums2.size)

    val head1 = createLinkedList(longArray)
    val head2 = createLinkedList(shortArray)

    var pointer1 = head1
    var pointer2 = head2

    for (i in 0..<(3)) {
        pointer1 = pointer1?.next
        pointer2 = pointer2?.next
    }

    pointer2?.next = pointer1?.next

    return Pair(head1, head2)
}
