package books.elements_of_programming_interviews.dynamic_programming

fun main() {
    println(fibonacci(8))
    println(fibonacciRecursive(8))
}

/**
 * F(n) = F(n-1) + F(n-2)
 * TC: exponential in n
 * TC: linear in n, albeit at the expense of O(n) storage
 */
private val cache: MutableMap<Int, Int> = mutableMapOf()
private fun fibonacci(n: Int): Int {
    if (n <= 1) {
        return n
    }
    cache.putIfAbsent(n, fibonacci(n - 1) + fibonacci(n - 2))
    return cache[n] ?: 0
}

/**
 * TC: O(n)
 * SC: O(1)
 */
private fun fibonacciRecursive(n: Int): Int {
    if (n <= 1) {
        return n
    }
    var fMinus2 = 0
    var fMinus1 = 1
    for (i in 2..n) {
        val f = fMinus1 + fMinus2
        fMinus2 = fMinus1
        fMinus1 = f
    }

    return fMinus1
}
