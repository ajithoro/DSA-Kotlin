package byte_byte_go.`02_hash_maps_and_sets`

fun main() {

}

/**
 * Brute Force
 */

/**
 * Implementation Hash Set
 * TC: O(m*n)
 * SC: O(m + n)
 */
fun zeroStrippingHashSet(matrix: List<List<Int>>): List<List<Int>> {
    val result: MutableList<MutableList<Int>> = matrix.map { row -> row.toMutableList() }.toMutableList()
    val zeroRowSet = mutableSetOf<Int>()
    val zeroColumnSet = mutableSetOf<Int>()
    // Pass 1: Traverse through the matrix to identify the rows and columns
    // containing zeros and store their indexes in the appropriate hash sets.
    for (row in matrix.indices) {
        for (column in matrix[row].indices) {
            if (matrix[row][column] == 0) {
                zeroRowSet.add(row)
                zeroColumnSet.add(column)
            }
        }
    }
    // Pass 2: Set any cell in the matrix to zero if its row index is in 'zeroRows'
    // or its column index is in 'zeroCols'.

    for (row in matrix.indices) {
        for (column in matrix[row].indices) {
            if (zeroRowSet.contains(row) || zeroColumnSet.contains(column)) {
                result[row][column] = 0
            }
        }
    }
    return result
}
