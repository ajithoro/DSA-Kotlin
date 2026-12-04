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

/**
 * In place implementation
 *
 * Complexity Analysis
 *
 * Time complexity: The time complexity of zero_striping is O(m∙ n)
 * . Here’s why:
 * Checking the first row for zeros takes time, and checking the first column takes O(m) O(n)
 * time.
 * Then, we perform two passes of the entire matrix, one to mark 0s and another to
 * update the matrix based on those markers. Each
 * pass takes time.
 * O(m∙ n)
 * Finally, we iterate through the first row and first column up to once each, which
 * takes and O(m) O(n)
 * time, respectively.
 * Therefore, the overall time complexity is .
 * O(m) + O(n) + O(m∙ n) = O(m∙ n)
 * Space complexity: The space complexity is O(1)
 * because we use the first row and column as markers to track which rows and columns contain
 * zeros, instead of using auxiliary data structures.
 */

fun zeroStrippingInPlace(matrix: List<List<Int>>): List<List<Int>> {
    val result: MutableList<MutableList<Int>> = matrix.map { row -> row.toMutableList() }.toMutableList()
    var firstRowHasZero = false
    var firstColumnHasZero = false


    // Check if the first column initially contains a zero.
    for (row in matrix.indices) {
        if (matrix[row][0] == 0) {
            firstColumnHasZero = true
            break
        }
    }

    // Check if the first row initially contains a zero.
    for (column in matrix[0].indices) {
        if (matrix[0][column] == 0) {
            firstRowHasZero = true
            break
        }
    }

    // Use the first row and column as markers. If an element in the submatrix is zero,
// mark its corresponding row and column in the first row and column as 0.
    for (row in 1..matrix.lastIndex) {
        for (column in 1..matrix[row].lastIndex) {
            if (matrix[row][column] == 0) {
                result[0][column] = 0
                result[row][0] = 0
            }
        }
    }

    // Update the submatrix using the markers in the first row and column.
    for (row in 1..matrix.lastIndex) {
        for (column in 1..matrix[row].lastIndex) {
            if (matrix[row][0] == 0 || matrix[0][column] == 0) {
                result[row][column] = 0
            }
        }
    }

    // If the first column had a zero initially, set all elements in the first column to zero.
    if (firstColumnHasZero) {
        for (row in matrix.indices) {
            result[row][0] = 0
        }
    }

    // If the first row had a zero initially, set all elements in the first row to zero.
    if (firstRowHasZero) {
        for (column in matrix[0].indices) {
            result[0][column] = 0
        }
    }

    return result
}
