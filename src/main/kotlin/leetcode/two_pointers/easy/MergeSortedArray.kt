package leetcode.two_pointers.easy

fun main() {

}

/**
 * TC: O(n)
 * SC: O(1)
 */
fun merge(nums1: IntArray, m: Int, nums2: IntArray, n: Int): Unit {
    var n = n - 1
    var m = m - 1

    for (index in nums1.lastIndex downTo 0) {
        if (m >= 0 && n >= 0 && nums1[m] >= nums2[n]) {
            nums1[index] = nums1[m]
            nums1[m] = 0
            m--
        } else if (m >= 0 && n >= 0) {
            nums1[index] = nums2[n]
            n--
        } else {
            if (m >= 0) {
                nums1[index] = nums1[m]
                m--
            }

            if (n >= 0) {
                nums1[index] = nums2[n]
                n--
            }
        }
    }
}
