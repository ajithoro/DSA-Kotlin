package leetcode.two_pointers.easy

fun main() {
    println(removeElement(intArrayOf(3,2,2,3), 3))
    println(removeElement(intArrayOf(0,1,2,2,3,0,4,2), 2))
}

/**
 * TC: O(n)
 * SC: O(1)
 */
fun removeElement(nums: IntArray, `val`: Int): Int {
    var left = 0

    for (right in nums.lastIndex downTo 0) {
        while (left <= nums.lastIndex && nums[left] != `val`) {
            left++
        }
        if (left < right && nums[right] != `val`) {
            nums[left] = nums[right].also { nums[right] = nums[left] }
            left++
        }
    }
    return left
}
