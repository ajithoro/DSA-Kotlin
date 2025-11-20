package books.elements_of_programming_interviews.dynamic_programming

import kotlin.math.max

fun main() {
    println(findMaximumSubarray(List(10) { it + 1 }))
}

/**
 * TODO(Previous analysis)
 */

/**
 * Using DP. Suppose we know the maximum subarray ending at i (inclusive), for all i < j call these maximum subarray
 * sums B[i]. Then there are only two possibilities for the maximum subarray that ends at j (inclusive)
 * (i) It is just the element A[j], or
 * (ii) It includes earlier entries, in which case it is B[i-1] + A[i]
 * Therefore B[i] = max(A[i], B[i-1] + A[i]). Since the maximum subarray ends at some index, the answer is the maximum
 * entry in B (or 0 if entries are negative).
 *
 * TC: O(n)
 * SC: O(1)
 */
private fun findMaximumSubarray(list: List<Int>): Int {
    var maxSeen = 0
    var maxEnd = 0
    for (element in list) {
        maxEnd = max(element, element + maxEnd)
        maxSeen = max(maxSeen, maxEnd)
    }

    return maxSeen
}
