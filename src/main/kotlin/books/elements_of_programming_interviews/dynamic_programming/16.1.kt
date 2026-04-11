package books.elements_of_programming_interviews.dynamic_programming

fun main() {
    println(numCombinationsForFinalScore(12, listOf(2, 3, 7)))
}

/**
 * TODO("Do it again")
 */
private fun numCombinationsForFinalScore(finalScore: Int, individualPlayScores: List<Int>): Int {
    val numCombinationsForScore = Array(individualPlayScores.size) { Array(finalScore + 1) { 0 } }

    for (i in 0..individualPlayScores.lastIndex) {
        numCombinationsForScore[i][0] = 1 // One way to reach 0.

        for (j in 1..finalScore) {
            val withoutThisPlay = if (i - 1 >= 0) numCombinationsForScore[i - 1][j] else 0
            val withThisPlay =
                if (j >= individualPlayScores[i]) numCombinationsForScore[i][j - individualPlayScores[i]] else 0
            numCombinationsForScore[i][j] = withoutThisPlay + withThisPlay
        }
    }

    println(numCombinationsForScore.joinToString { it -> it.joinToString() + "\n" })

    return numCombinationsForScore[individualPlayScores.lastIndex][finalScore]
}
