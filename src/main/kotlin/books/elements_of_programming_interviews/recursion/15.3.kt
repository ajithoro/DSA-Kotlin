package books.elements_of_programming_interviews.recursion

import kotlin.math.abs

fun main() {
    println(nQueens(6))
    println(nQueens(4))
}

/**
 * Hint: If the first queen is placed at (i,j), where can the remaining queens definitely not be placed?
 *
 * Brute force: A brute force approach is to consider all possible placements of the n queens, there are (n^2, n)
 * nC^(n^2) possible placements which grows very large with n
 *
 * Since we never would place two queens on the same row, a much faster solution is to enumerate placements that use
 * distinct rows. Such a placement cannot lead to conflicts on rows, but it may lead to conflicts on columns and
 * diagonals. It can be represented by an array of length n, where the ith entry is the location of the queen on row i
 *
 * TC is at least the number of non-attacking placements. Nobody knows how many non-attacking placements there are as a
 * function of n, but it increases very rapidly with n, and is no more than n! (since each queen must be on a different
 * row).
 */
private fun nQueens(nQueens: Int): List<List<Int>> {
    val result = mutableListOf<List<Int>>()
    solveNQueens(nQueens, 0, mutableListOf(), result)

    return result
}

private fun solveNQueens(
    nQueens: Int,
    row: Int,
    colPlacement: MutableList<Int>,
    result: MutableList<List<Int>>
) {
    if (row == nQueens) {
        // All queens are legally placed.
        val list = mutableListOf<Int>()
        list.addAll(colPlacement)
        // we add a copy since subsequent calls modify colPlacement
        result.add(list)
    } else {
        for (column in 0..<nQueens) {
            colPlacement.add(column)
            if (isValidPlacement(colPlacement)) {
                solveNQueens(nQueens, row + 1, colPlacement, result)
            }
            colPlacement.removeAt(colPlacement.lastIndex)
        }
    }
}

private fun isValidPlacement(columnPlacement: List<Int>): Boolean {
    val rowId = columnPlacement.lastIndex
    for (i in 0..<rowId) {
        val diff = abs(columnPlacement[i] - columnPlacement[rowId])
        if (diff == 0 || diff == rowId - i) {
            return false
        }
    }

    return true
}
