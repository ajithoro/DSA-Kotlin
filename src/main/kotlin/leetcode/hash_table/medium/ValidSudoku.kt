package leetcode.hash_table.medium

fun isValidSudoku(board: Array<CharArray>): Boolean {
    val rowSets = Array(board.size) { mutableSetOf<Char>() }
    val colSets = Array(board[0].size) { mutableSetOf<Char>() }
    val subgridSets = Array(board.size/3) { Array(board[0].size/3) { mutableSetOf<Char>() }}

    for (row in board.indices) {
        for (col in board[row].indices) {
            val char = board[row][col]
            if (char == '.') {
                continue
            }
            if (rowSets[row].contains(char)) {
                return false
            }
            if (colSets[col].contains(char)) {
                return false
            }
            if (subgridSets[row / 3][col / 3].contains(char)) {
                return false
            }
            rowSets[row].add(char)
            colSets[col].add(char)
            subgridSets[row / 3][col / 3].add(char)
        }
    }
    return true
}
