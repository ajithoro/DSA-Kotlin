package books.elements_of_programming_interviews.dynamic_programming

fun main() {
    println(computeBinomialCoefficient(5, 2))
}

/**
 * TODO()
 */
private fun computeBinomialCoefficient(n: Int, k: Int): Int {
    return computeXChooseY(n, k, MutableList(n + 1) { MutableList(k + 1) { 0 } })
}

private fun computeXChooseY(
    x: Int,
    y: Int,
    xChooseY: MutableList<MutableList<Int>>
): Int {
    if (y == 0 || x == y) {
        return 1
    }
    if (xChooseY[x][y] == 0) {
        val withoutY = computeXChooseY(x - 1, y, xChooseY)
        val withY = computeXChooseY(x - 1, y - 1, xChooseY)
        xChooseY[x][y] = withoutY + withY
    }

    return xChooseY[x][y]
}
