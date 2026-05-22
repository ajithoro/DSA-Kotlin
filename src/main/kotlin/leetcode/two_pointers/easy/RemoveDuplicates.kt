package leetcode.two_pointers.easy

fun main() {
    var array = intArrayOf(0,0,1,1,1,2,2,3,3,4)
    println(removeDuplicates(array))
    println(array.toList())
    array = intArrayOf(1,1,2)
    println(removeDuplicates(array))
    println(array.toList())
}

/**
 * TC: O(n)
 * SC: O(1)
 */
fun removeDuplicates(nums: IntArray): Int {
    var left = 0
    var currentUniqueElementFound = 0
    for (right in nums.indices) {
        if (right == 0) {
            currentUniqueElementFound = nums[0]
            left++
            continue
        }
        if (currentUniqueElementFound < nums[right]) {
            currentUniqueElementFound = nums[right]
            if (left != right) {
                nums[left] = nums[right].also { nums[right] = nums[left] }
            }
            left++
        }
    }

    return left
}
