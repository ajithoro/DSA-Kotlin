package byte_byte_go.`01_two_pointers`

import kotlin.math.max
import kotlin.math.min

fun main() {
    println(largestContainer(emptyList()))
    println(largestContainer(listOf(1)))
    println(largestContainer(listOf(0, 1, 0)))
    println(largestContainer(listOf(3, 3, 3, 3)))
    println(largestContainer(listOf(1, 2, 3)))
    println(largestContainer(listOf(3, 2, 1)))
}

/**
 * TODO()
 * Brute force
 */

/**
 * TC: O(n)
 * SC: O(1)
 */
fun largestContainer(heightList: List<Int>): Int {
    var maxWater = 0
    var left = 0
    var right = heightList.lastIndex

    while (left < right) {
        // Calculate the water contained between the current pair of lines.
        val currentMaxWater = min(heightList[left], heightList[right]) * (right - left)
        maxWater = max(maxWater, currentMaxWater)
        // Move the pointers inward, always moving the pointer at the shorter line. If
        // both lines have the same height, move both pointers inward.
        if (heightList[left] < heightList[right]) {
            left++
        } else if (heightList[left] > heightList[right]) {
            right--
        } else {
            left++
            right--
        }
    }

    return maxWater
}
