package books.elements_of_programming_interviews.recursion

import kotlin.math.max
import kotlin.math.min

fun main() {
    println(gcd(4, 16))
    println(gcd(16, 4))
    println(gcd(4, 18))
    println(gcd(18, 4))
}

/**
 * if y > x
 * gcd(x, y) = gcd(x, y-x)
 * gcd(x, y) = gcd(x, y%x)
 *
 * Since with each recursive step one of the arguments is at least halved,
 * it means that the time complexity is O(log max(x,y)). Put another way,
 * TC is O(n), where n is the number of bits needed to represent the inputs. The SC is
 * also O(n), which is the maximum depth of the function call stack. (it is easy
 * to replace with a loop, thereby reducing the SC to O(1))
 */
fun gcd(x: Int, y: Int): Int {
    val a = max(x, y)
    val b = min(x, y)
    return if (b == 0) a else gcd(b, a % b)
}
