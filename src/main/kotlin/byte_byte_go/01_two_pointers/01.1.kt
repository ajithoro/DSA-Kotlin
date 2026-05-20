package byte_byte_go.`01_two_pointers`

fun main() {
    println(pairSumBruteForce(emptyList(), 0))
    println(pairSumBruteForce(listOf(1), 1))
    println(pairSumBruteForce(listOf(2, 3), 5))
    println(pairSumBruteForce(listOf(2, 4), 5))
    println(pairSumBruteForce(listOf(2, 2, 3), 5))
    println(pairSumBruteForce(listOf(-1, 2, 3), 2))
    println(pairSumBruteForce(listOf(-3, -2, -1), -5))

    println(pairSumOptimal(emptyList(), 0))
    println(pairSumOptimal(listOf(1), 1))
    println(pairSumOptimal(listOf(2, 3), 5))
    println(pairSumOptimal(listOf(2, 4), 5))
    println(pairSumOptimal(listOf(2, 2, 3), 5))
    println(pairSumOptimal(listOf(-1, 2, 3), 2))
    println(pairSumOptimal(listOf(-3, -2, -1), -5))
}

/**
 * Brute force
 * TC: O(n^2)
 * SC: O(1)
 */
fun pairSumBruteForce(list: List<Int>, target: Int): List<Int> {
    val resultList = mutableListOf<Int>()
    for (i in list.indices) {
        for (j in i + 1..list.lastIndex) {
            if (list[i] + list[j] == target) {
                resultList.add(i)
                resultList.add(j)
                return resultList
            }
        }
    }
    return resultList
}

/**
 * Optimal solution
 * TC: O(n)
 * SC: O(1)
 */

fun pairSumOptimal(list: List<Int>, target: Int): List<Int> {
    val resultList = mutableListOf<Int>()
    var left = 0
    var right = list.lastIndex
    while (left < right) {
        if (list[left] + list[right] == target) {
            resultList.add(left)
            resultList.add(right)
            return resultList
        } else if (list[left] + list[right] < target) {
            left++
        } else {
            right--
        }
    }
    return resultList
}
