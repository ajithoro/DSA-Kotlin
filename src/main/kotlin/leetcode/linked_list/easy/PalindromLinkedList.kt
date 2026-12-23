package leetcode.linked_list.easy

import byte_byte_go.`03_linked_lists`.ListNode

fun main() {

}

/**
 * Example:
 * var li = ListNode(5)
 * var v = li.`val`
 * Definition for singly-linked list.
 * class ListNode(var `val`: Int) {
 *     var next: ListNode? = null
 * }
 */
class Solution {
    fun isPalindrome(head: ListNode?): Boolean {
        if (head == null) {
            return true
        }

        val midNode = middleNode(head)
        val secondHead = reverseLinkedList(midNode)

        var ptr1 = head
        var ptr2 = secondHead

        while (ptr2 != null) {
            if (ptr1?.`val` != ptr2.`val`) {
                return false
            }
            ptr1 = ptr1.next
            ptr2 = ptr2.next
        }

        return true
    }

    fun reverseLinkedList(head: ListNode?): ListNode? {
        var prevNode: ListNode? = null
        var currNode = head

        while (currNode != null) {
            val nextNode = currNode.next
            currNode.next = prevNode
            prevNode = currNode
            currNode = nextNode
        }

        return prevNode
    }

    fun middleNode(head: ListNode?): ListNode? {
        var slow = head
        var fast = head

        while(fast?.next != null) {
            slow = slow?.next
            fast = fast.next?.next
        }

        return slow
    }
}
