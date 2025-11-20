package books.elements_of_programming_interviews.dynamic_programming

fun main() {
    println(numberOfWays(5, 5))
}

/**
 * TODO()
 */
private fun numberOfWays(n: Int, m: Int): Int {
    return computeNumberOfWaysToXY(n - 1, m - 1, MutableList(n) { MutableList(m) { 0 } })
}

private fun computeNumberOfWaysToXY(
    x: Int,
    y: Int,
    numberOfWays: MutableList<MutableList<Int>>
): Int {
    if (x == 0 && y == 0) {
        return 1
    }
    if (numberOfWays[x][y] == 0) {
        val waysTop = if (x == 0) 0 else computeNumberOfWaysToXY(x - 1, y, numberOfWays)
        val waysLeft = if (y == 0) 0 else computeNumberOfWaysToXY(x, y - 1, numberOfWays)
        numberOfWays[x][y] = waysTop + waysLeft
    }

    return numberOfWays[x][y]
}
