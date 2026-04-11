package books.elements_of_programming_interviews.recursion

fun main() {
    println(palindromeDecompositions("611116"))
    println(palindromeDecompositions("0204451881"))
}

/**
 * TODO("Do it again")
 */
private fun palindromeDecompositions(text: String): List<List<String>> {
    val result = mutableListOf<List<String>>()
    directedPalindromeDecompositions(text, 0, mutableListOf(), result)

    return result
}
private fun directedPalindromeDecompositions(
    text: String,
    offset: Int,
    partialPartition: MutableList<String>,
    result: MutableList<List<String>>
) {
    if (offset == text.length) {
        result.add(partialPartition.toList())
        return
    }
    for (i in (offset + 1)..text.length) {
        val prefix = text.substring(offset, i)
        if (isPalindrome(prefix)) {
            partialPartition.add(prefix)
            directedPalindromeDecompositions(text, i, partialPartition, result)
            partialPartition.removeLast()
        }
    }
}

private fun isPalindrome(prefix: String): Boolean {
    var start = 0
    var end = prefix.lastIndex

    while (start < end) {
        if (prefix[start] != prefix[end]) {
            return false
        }
        start++
        end--
    }

    return true
}
