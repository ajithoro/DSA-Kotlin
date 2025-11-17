package books.elements_of_programming_interviews.recursion

fun main() {
    println(generatePowerSet(listOf(0, 1, 2)))
}

/**
 * TODO(1)
 */
private fun generatePowerSet(inputSet: List<Int>): List<List<Int>> {
    val powerSet: MutableList<List<Int>> = mutableListOf()
    directedPowerSet(inputSet, 0, mutableListOf(), powerSet)
    return powerSet
}

// Generate all subsets whose intersection with inputSet[0], ...,
// inputSet[toBeSelected - 1] is exactly selectedSoFar.
private fun directedPowerSet(
    inputSet: List<Int>,
    toBeSelected: Int,
    selectedSoFar: MutableList<Int>,
    powerSet: MutableList<List<Int>>
) {
    if (toBeSelected == inputSet.size) {
        powerSet.add(selectedSoFar.toList())
        return
    }
    // Generate all subsets that contain inputSet[toBeSelected].
    selectedSoFar.add(inputSet[toBeSelected])
    directedPowerSet(inputSet, toBeSelected + 1, selectedSoFar, powerSet)
    // Generate all subsets that do not contain inputSet[toBeSelected]
    selectedSoFar.removeAt(selectedSoFar.lastIndex)
    directedPowerSet(inputSet, toBeSelected + 1, selectedSoFar, powerSet)
}

/**
 * TODO
 */
private fun generatePowerSetII(inputSet: List<Int>): List<List<Int>> {
    val powerSet: MutableList<List<Int>> = mutableListOf()
    return powerSet
}
