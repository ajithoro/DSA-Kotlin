package books.elements_of_programming_interviews.recursion

fun main() {
    println(computeTowerHanoi(1))
    println(computeTowerHanoi(2))
    println(computeTowerHanoi(3))
    println(computeTowerHanoi(4))
    println(computeTowerHanoi(5))
}

/**
 * Hint: If you know how to transfer top n-1 rings, how does that help move the nth ring?
 *
 * The number of moves, T(n), satisfies the following recurrence: T(n) = T(n-1) + 1 + T(n-1) = 1 + 2T(n-1).
 * The first T(n-1) corresponds to the transfer of the top n-1 rings from P0 to P2, and the second T(n-1) corresponds to
 * the transfer from P2 to P1. This recurrence solves to T(n) = 2^n-1. One way to see this is to unwrap the recurrence:
 * T(n) = 1+2+3+....+(2^k)T(n-k). Printing a single move takes O(1) time, so the TC is O(2^n)
 */

private const val NUM_PEGS = 3
private fun computeTowerHanoi(numRings: Int): List<List<Int>> {
    val pegs: List<ArrayDeque<Int>> = (0..<NUM_PEGS).map { ArrayDeque() }

    // Initialize pegs
    for (i in numRings downTo 1) {
        pegs[0].addLast(i)
    }

    val result: MutableList<List<Int>> = mutableListOf()
    computeTowerHanoiSteps(numRings, pegs, 0, 1, 2, result)
    return result
}

private fun computeTowerHanoiSteps(
    numRingsToMove: Int,
    pegs: List<ArrayDeque<Int>>,
    fromPeg: Int,
    toPeg: Int,
    usePeg: Int,
    result: MutableList<List<Int>>
) {
    if (numRingsToMove <= 0) {
        return
    }

    computeTowerHanoiSteps(numRingsToMove - 1, pegs, fromPeg, usePeg, toPeg, result)
    pegs[toPeg].addLast(pegs[fromPeg].removeLast())
    result.add(listOf(fromPeg, toPeg))
    computeTowerHanoiSteps(numRingsToMove - 1, pegs, usePeg, toPeg, fromPeg, result)
}
