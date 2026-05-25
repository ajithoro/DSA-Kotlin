package byte_byte_go.`01_two_pointers`

fun main() {
    println(nextLexicographicalSequence("a"))
    println(nextLexicographicalSequence("aaaa"))
    println(nextLexicographicalSequence("ynitsed"))
}

/**
 * TC: O(n)
 * SC: O(n)
 */
fun nextLexicographicalSequence(inputString: String): String {
    // Locate the pivot, which is the first character from the right that breaks
    // non-increasing order. Start searching from the second-to-last position.
    val chars = inputString.toCharArray()
    var pivot = chars.lastIndex - 1
    while (pivot >= 0 && chars[pivot] >= chars[pivot + 1]) {
        pivot--
    }
    // If pivot is not found, the string is already in its largest permutation. In
    // this case, reverse the string to obtain the smallest permutation.
    if (pivot == -1) {
        return String(chars.reversedArray())
    }
    // Find the rightmost successor to the pivot.
    var rightMostSuccessor = chars.lastIndex
    while (chars[rightMostSuccessor] <= chars[pivot]) {
        rightMostSuccessor--
    }
    // Swap the rightmost successor with the pivot to increase the lexicographical
    // order of the suffix.
    chars[rightMostSuccessor] = chars[pivot].also { chars[pivot] = chars[rightMostSuccessor] }
    // Reverse the suffix after the pivot to minimize its permutation.
    chars.reverse(pivot + 1, chars.size)

    return String(chars)
}
