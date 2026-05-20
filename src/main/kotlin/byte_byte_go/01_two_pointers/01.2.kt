package byte_byte_go.`01_two_pointers`

fun main() {
    println(tripletSum(emptyList()))
    println(tripletSum(listOf(0)))
    println(tripletSum(listOf(1, -1)))
    println(tripletSum(listOf(0, 0, 0)))
    println(tripletSum(listOf(1, 0, 1)))
    println(tripletSum(listOf(0, 0, 1, -1, 1, -1)))
}

/**
 * TODO()
 * Brute force
 * TC: O(n^3)
 * SC: O(1)
 */

/**
 * Optimal Solution
 * TC: O(n^2)
 * SC: O(n) by timsort algo
 */
fun tripletSum(list: List<Int>): List<List<Int>> {
    val tripletList = mutableListOf<List<Int>>()
    // Sort the input list
    val sortedList = list.sorted()
    for (i in sortedList.indices) {
        // Optimization: triplets consisting of only positive numbers will never sum to 0.
        if (sortedList[i] > 0) {
            break
        }
        // To avoid duplicate triplets, skip `a` if it's the same as the previous number
        if (i > 0 && sortedList[i] == sortedList[i - 1]) {
            continue
        }
        // Find all pairs that sum to a target of '-a' ('-sortedList[i]')
        val pairs = pairSumSortedAllPairs(sortedList, i + 1, -sortedList[i])
        for (pair in pairs) {
            val triplet = mutableListOf<Int>()
            triplet.add(sortedList[i])
            triplet.addAll(pair)
            tripletList.add(triplet)
        }
    }
    return tripletList
}

fun pairSumSortedAllPairs(list: List<Int>, start: Int, target: Int): List<List<Int>> {
    val pairList = mutableListOf<List<Int>>()
    var left = start
    var right = list.lastIndex
    while (left < right) {
        val sum = list[left] + list[right]
        if (sum == target) {
            val pair = mutableListOf<Int>()
            pair.add(list[left])
            pair.add(list[right])
            pairList.add(pair)

            left++

            // To avoid duplicate '[b, c]' pairs, skip 'b' if it's the same as the previous number
            while (left < right && list[left] == list[left - 1]) {
                left++
            }
        } else if (sum < target) {
            left++
        } else {
            right--
        }
    }
    return pairList
}
