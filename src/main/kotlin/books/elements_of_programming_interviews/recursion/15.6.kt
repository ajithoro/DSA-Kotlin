package books.elements_of_programming_interviews.recursion

fun main() {
    println(combinations(4, 2))
}

/**
 * TODO(Revisit this to understand)
 */
private fun combinations(n: Int, k: Int): List<List<Int>> {
    val result: MutableList<List<Int>> = mutableListOf()
    directedCombinations(n, k, 1, mutableListOf(), result)

    return result
}

private fun directedCombinations(
    n: Int,
    k: Int,
    offset: Int,
    partialCombination: MutableList<Int>,
    result: MutableList<List<Int>>
) {
    if (partialCombination.size == k) {
        result.add(partialCombination.toList())
        return
    }
    // Generate remaining combinations over {offset,..., n-1} of size numRemaining
    val numRemaining = k - partialCombination.size
    for (i in offset..<n + 1) {
        if (numRemaining <= n - i + 1) {
            partialCombination.add(i)
            directedCombinations(n, k, i + 1, partialCombination, result)
            partialCombination.removeAt(partialCombination.lastIndex)
        }
    }
}
