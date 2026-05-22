package byte_byte_go.`01_two_pointers`

fun main() {
    println(isPalindromeValid(""))
    println(isPalindromeValid("a"))
    println(isPalindromeValid("aa"))
    println(isPalindromeValid("ab"))
    println(isPalindromeValid("!, (?)"))
    println(isPalindromeValid("12.02.2021"))
    println(isPalindromeValid("21.02.2021"))
    println(isPalindromeValid("hello, world!"))
}

/**
 * TC: O(n)
 * SC: O(1)
 */
fun isPalindromeValid(inputString: String): Boolean {
    var left = 0
    var right = inputString.lastIndex

    while (left < right) {
        // Skip non-alphanumeric characters from the left.
        while (left < right && !inputString[left].isLetterOrDigit()) {
            left++
        }
        // Skip non-alphanumeric characters from the right.
        while (left < right && !inputString[right].isLetterOrDigit()) {
            right--
        }
        // If the characters at the left and right pointers don’t match, the string is
        // not a palindrome.
        if (inputString[left] != inputString[right]) {
            return false
        }
        left++
        right--
    }

    return true
}
