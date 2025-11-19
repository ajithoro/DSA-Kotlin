package leetcode.recursion.easy

fun main() {
    println(isPowerOfTwo(0))
    println(isPowerOfTwo(-16))
}

/**
 * Recursion
 * TODO(Bitwise manipulation)
 */
private fun isPowerOfTwo(n: Int): Boolean {
    if (n <= 0) {
        return false
    }
    if (n == 1) {
        return true
    }
    return (n % 2 == 0) && isPowerOfTwo(n / 2)
}

/**
 *
 */
