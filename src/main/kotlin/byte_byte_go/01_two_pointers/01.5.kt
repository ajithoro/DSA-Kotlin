package byte_byte_go.`01_two_pointers`

fun main() {
    println(shiftZerosToTheEnd(emptyList()))
    println(shiftZerosToTheEnd(listOf(0)))
    println(shiftZerosToTheEnd(listOf(1)))
    println(shiftZerosToTheEnd(listOf(0, 0, 0)))
    println(shiftZerosToTheEnd(listOf(1, 3, 2)))
    println(shiftZerosToTheEnd(listOf(1, 1, 1, 0, 0)))
    println(shiftZerosToTheEnd(listOf(0, 0, 1, 1, 1)))
}

/**
 * TODO()
 * Brute force
 */

/**
 * TC: O(n)
 * SC: O(1)
 */
fun shiftZerosToTheEnd(numList: List<Int>): List<Int> {
    val resultList = numList.toMutableList()
    // The 'left' pointer is used to position non-zero elements.
    var left = 0
    // Iterate through the array using a 'right' pointer to locate non-zero
    // elements.
    for (right in resultList.indices) {
        if (resultList[right] != 0) {
            if (right != left) {
                // Swap numList[left] and numList[right].
                resultList[left] = resultList[right].also { resultList[right] = resultList[left] }
            }
            // Increment 'left' since it now points to a position already occupied
            // by a non-zero element.
            left++
        }
    }

    return resultList
}
