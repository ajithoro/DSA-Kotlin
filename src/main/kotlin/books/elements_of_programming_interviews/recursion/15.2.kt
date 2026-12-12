package books.elements_of_programming_interviews.recursion

fun main() {
    println(phoneMnemonic("234"))
    println(phoneMnemonic("01"))
}

/**
 * Hint: Use recursion
 *
 * For a 7-digit phone number, the brute-force approach is to form 7 ranges of characters,
 * one for each digit. We use 7 nested for-loops where the iteration variables corresponds
 * to the 7 ranges to enumerate all possible mnemonics. The drawbacks of such an approach
 * are its repetitiveness in code and its inflexibility. As a general rule, any such
 * enumeration is best computed using recursion. The execution path is very similar to that
 * of the brute-force approach, but the compiler handles the looping.
 *
 * Since there are no more than 4 possible characters for each digit, the number of
 * recursive calls, T(n), satisfies T(n)<=4T(n-1), where n is the number of digits
 * in the number. This solves to T(n) = O(4^n). For the function calls
 * that entail recursion, the time spent within the function, not including the
 * recursive calls, is O(1). Each base case entails making a copy of a string and adding
 * it to the result. Since each such string has length n, each base
 * case takes time O(n). Therefore, the time complexity is O((4^n)n)
 */

/**
 * This mapping can be a string list. In that case use
 * mapping[phoneNumber[digit] - '0'] to get first entry in the list and so on
 */
private val mapping = mapOf(
    '0' to "0",
    '1' to "1",
    '2' to "ABC",
    '3' to "DEF",
    '4' to "GHI",
    '5' to "JKL",
    '6' to "MNO",
    '7' to "PQRS",
    '8' to "TUV",
    '9' to "WXYZ"
)

private fun phoneMnemonic(phoneNumber: String): List<String> {
    val result = mutableListOf<String>()
    phoneMnemonicHelper(phoneNumber, 0, CharArray(phoneNumber.length), result)

    return result
}

private fun phoneMnemonicHelper(
    phoneNumber: String,
    digit: Int,
    partialMnemonic: CharArray,
    mnemonics: MutableList<String>
) {
    if (digit == phoneNumber.length) {
        // All digits are processed, so add partial mnemonic to mnemonics.
        // (We add a copy since subsequent calls modify partialMnemonic.)
        mnemonics.add(String(partialMnemonic))
    } else {
        // Try all possible characters for this digit.
        for (i in 0 until (mapping[phoneNumber[digit]]?.length ?: 0)) {
            val char = mapping[phoneNumber[digit]]?.get(i) ?: '0'
            partialMnemonic[digit] = char
            phoneMnemonicHelper(phoneNumber, digit + 1, partialMnemonic, mnemonics)
        }
    }
}
