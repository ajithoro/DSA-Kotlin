package byte_byte_go.`02_hash_maps_and_sets`

import kotlin.math.max

fun main() {
    println(longestChainOfConsecutiveNumbers(intArrayOf()))
    println(longestChainOfConsecutiveNumbers(intArrayOf(1,6,2,5,8,7,10,3)))

    println(longestChain(intArrayOf()))
    println(longestChain(intArrayOf(1,6,2,5,8,7,10,3)))
}

/**
 * Brute Force
 * TC: O(n^3)
 * SC: O(1)
 */
fun longestChainOfConsecutiveNumbers(nums: IntArray): Int {

    if (nums.isEmpty()) return 0
    var longestChain = 0

    for (num in nums) {
        var currentNum = num
        var currentChain = 1
        while (nums.contains(currentNum + 1)) {
            currentNum++
            currentChain++
        }
        longestChain = max(longestChain, currentChain)
    }

    return longestChain
}

/**
 * Optimal Solution
 * TC: O(n)
 * SC: O(n)
 */
fun longestChain(nums: IntArray): Int {
    var longestChain = 0
    val set = setOf(*nums.toTypedArray())

    for (num in nums) {
        if (!set.contains(num - 1)) {
            var currentNum = num
            var currentChain = 1

            while (set.contains(currentNum + 1)) {
                currentNum++
                currentChain++
            }

            longestChain = max(longestChain, currentChain)
        }
    }

    return longestChain
}
