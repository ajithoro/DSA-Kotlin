package books.elements_of_programming_interviews.recursion

fun main() {
    println(generateBalancedParentheses(3))
}

/**
 * TODO("Do it again")
 */
private fun generateBalancedParentheses(numPairs: Int): List<String> {
    val result = mutableListOf<String>()
    directedGenerateBalancedParentheses(numPairs, numPairs, "", result)

    return result
}

private fun directedGenerateBalancedParentheses(
    numLeftParensNeeded: Int,
    numRightParensNeeded: Int,
    validPrefix: String,
    result: MutableList<String>
) {
    if (numRightParensNeeded == 0) {
        result.add(validPrefix)
        return
    }

    if (numLeftParensNeeded > 0) { // Able to insert '('.
        directedGenerateBalancedParentheses(
            numLeftParensNeeded - 1, numRightParensNeeded, "$validPrefix(", result
        )
    }
    if (numLeftParensNeeded < numRightParensNeeded) { // Able to insert ')'.
        directedGenerateBalancedParentheses(
            numLeftParensNeeded, numRightParensNeeded - 1, "$validPrefix)",
            result
        )
    }
}
