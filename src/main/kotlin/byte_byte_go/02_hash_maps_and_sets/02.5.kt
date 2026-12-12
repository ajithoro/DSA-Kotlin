package byte_byte_go.`02_hash_maps_and_sets`

fun main() {

    println(geometricSequenceTriplets(intArrayOf(2,1,2, 4, 8,8), 2))
}

/**
 * Brute Force
 * TC: O(n^3)
 * SC: O(1)
 *
 * Optimization with linear search in left array and right array
 * TC: O(n^2)
 * SC: O(1)
 *
 * Optimal Solution using left hash map and right hash map
 * TC: O(n)
 * SC: O(n)
 */
fun geometricSequenceTriplets(nums: IntArray, ratio: Int): Int {
    if (nums.size < 3) {
        return 0
    }
    val leftMap = mutableMapOf<Int, Int>()
    val rightMap = mutableMapOf<Int, Int>()
    var count = 0

    for (num in nums) {
        rightMap[num] = rightMap.getOrDefault(num, 0) + 1
    }

    for (num in nums) {
        rightMap[num] = rightMap.getOrDefault(num, 0) - 1

        if (num % ratio == 0) {
            count += leftMap.getOrDefault(num / ratio, 0) * rightMap.getOrDefault(num * ratio, 0)
        }

        leftMap[num] = leftMap.getOrDefault(num, 0) + 1
    }

    return count
}
