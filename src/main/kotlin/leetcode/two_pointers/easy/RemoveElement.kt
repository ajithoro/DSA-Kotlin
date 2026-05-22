package leetcode.two_pointers.easy

fun main() {
    var nums = intArrayOf(3, 2, 2, 3)
    println(removeElement(nums, 3))
    println(nums.toList())
    nums = intArrayOf(0, 1, 2, 2, 3, 0, 4, 2)
    println(removeElement(nums, 2))
    println(nums.toList())

    nums = intArrayOf(3, 2, 2, 3)
    println(removeElementPreservingRelativeOrder(nums, 3))
    println(nums.toList())
    nums = intArrayOf(0, 1, 2, 2, 3, 0, 4, 2)
    println(removeElementPreservingRelativeOrder(nums, 2))
    println(nums.toList())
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

fun removeElementPreservingRelativeOrder(nums: IntArray, `val`: Int): Int {
    var left = 0

    for (right in nums.indices) {
        if (nums[right] != `val`) {
            if (left != right) {
                nums[left] = nums[right].also { nums[right] = nums[left] }
            }
            left++
        }
    }

    return left
}
