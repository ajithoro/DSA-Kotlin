package byte_byte_go.`02_hash_maps_and_sets`

fun main() {
    val board = listOf(
        MutableList(9) { 0 },
        MutableList(9) { 0 },
        MutableList(9) { 0 },
        MutableList(9) { 0 },
        MutableList(9) { 0 },
        MutableList(9) { 0 },
        MutableList(9) { 0 },
        MutableList(9) { 0 },
        MutableList(9) { 0 },
    )

    board[0][0] =  3
    board[0][2] =  6
    board[0][4] =  5
    board[0][5] =  8
    board[0][6] =  4

    board[1][0] =  5
    board[1][1] =  2

    board[2][1] =  8
    board[2][2] =  7
    board[2][7] =  3
    board[2][8] =  1

    board[3][0] =  1
    board[3][2] =  2
    board[3][3] =  5
    board[3][6] =  3
    board[3][7] =  2

    board[4][0] =  9
    board[4][3] =  8
    board[4][4] =  6
    board[4][5] =  3
    board[4][8] =  5

    board[5][1] =  5
    board[5][4] =  9
    board[5][6] =  6

    board[6][1] =  3
    board[6][5] =  8
    board[6][6] =  2
    board[6][7] =  5

    board[7][1] =  1
    board[7][7] =  7
    board[7][8] =  4

    board[8][2] =  5
    board[8][3] =  2
    board[8][5] =  6

    println(verifySudokuBoard(board))

    board[3][7] =  9
    board[6][5] =  9

    println(verifySudokuBoard(board))
}

/**
 * TC: O(n^2)
 * SC: O(n^2)
 */
fun verifySudokuBoard(board: List<List<Int>>): Boolean {
    // Create hash sets for each row, column, and subgrid to keep track of numbers
    // previously seen on any given row, column, or subgrid.
    val rowSets = List(board.size) { mutableSetOf<Int>() }
    val columnSets = List(board.size) { mutableSetOf<Int>() }
    val subgridSets = List(board.size / 3) { List(board.size / 3) { mutableSetOf<Int>() } }

    for (i in board.indices) {
        for (j in board[i].indices) {
            val num = board[i][j]

            if (num == 0) {
                continue
            }
            // Check if 'num' has been seen in the current row, column, or subgrid.
            if (rowSets[i].contains(num)) {
                return false
            }
            if (columnSets[j].contains(num)) {
                return false
            }
            if (subgridSets[i / 3][j / 3].contains(num)) {
                return false
            }
            rowSets[i].add(num)
            columnSets[j].add(num)
            subgridSets[i / 3][j / 3].add(num)
        }
    }

    return true
}
