package byte_byte_go.`02_hash_maps_and_sets`

fun main() {
    println(pairSumUnsorted(listOf(-1, 3, 4, 2), 3))
}

/**
 * TODO()
 * Pair sum unsorted - two pass
 */

/**
 * TC: O(n)
 * SC: O(n)
 */
fun pairSumUnsorted(inputList: List<Int>, target: Int): List<Int> {
    val map = mutableMapOf<Int, Int>()
    val resultList = mutableListOf<Int>()
    inputList.forEachIndexed { index, item ->
        val compliment = target - item
        if (map.contains(compliment)) {
            map[compliment]?.let { resultList.add(it) }
            resultList.add(index)

            return resultList
        }
        map[item] = index
    }

    return resultList
}
