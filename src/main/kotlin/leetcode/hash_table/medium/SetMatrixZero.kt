package leetcode.hash_table.medium

class Solution {
    fun setZeroes(matrix: Array<IntArray>): Unit {
        var firstRowHasZero = false
        var firstColumnHasZero = false

        for (col in matrix[0].indices) {
            if (matrix[0][col] == 0) {
                firstRowHasZero = true
                break
            }
        }

        for (row in matrix.indices) {
            if (matrix[row][0] == 0) {
                firstColumnHasZero = true
                break
            }
        }

        for (row in 1..matrix.lastIndex) {
            for (col in 1..matrix[row].lastIndex) {
                if (matrix[row][col] == 0) {
                    matrix[0][col] = 0
                    matrix[row][0] = 0
                }
            }
        }

        for (row in 1..matrix.lastIndex) {
            for (col in 1..matrix[row].lastIndex) {
                if (matrix[row][0] == 0 || matrix[0][col] == 0) {
                    matrix[row][col] = 0
                }
            }
        }

        if (firstRowHasZero) {
            for (col in matrix[0].indices) {
                matrix[0][col] = 0
            }
        }

        if (firstColumnHasZero) {
            for (row in matrix.indices) {
                matrix[row][0] = 0
            }
        }
    }
}
