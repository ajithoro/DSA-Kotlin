package leetcode.hash_table.medium

import kotlin.math.max

fun main() {

}

fun longestConsecutive(nums: IntArray): Int {
    val set = setOf(*nums.toTypedArray())
    var longestChain = 0

    for (num in set) {
        if (!set.contains(num - 1)) {
            var currentChain = 1
            var currentNum = num
            while (set.contains(currentNum + 1)) {
                currentNum += 1
                currentChain += 1
            }
            longestChain = max(currentChain, longestChain)
        }
    }

    return longestChain
}
