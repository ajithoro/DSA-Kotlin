package leetcode.linked_list.easy

import byte_byte_go.`03_linked_lists`.ListNode

/**
 * TC: O(n+m)
 * SC: O(1)
 */

fun getIntersectionNode(headA: ListNode?, headB:ListNode?):ListNode? {
    if (headA == null || headB == null) {
        return null
    }
    var pointerA = headA
    var pointerB = headB

    while (pointerA != pointerB) {
        pointerA = if (pointerA != null) pointerA.next else headB
        pointerB = if (pointerB != null) pointerB.next else headA
    }

    return pointerA
}
