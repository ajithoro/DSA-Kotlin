package books.elements_of_programming_interviews.arrays

fun main() {
    println(nextPermutation(mutableListOf(6, 2, 1, 5, 4, 3, 0)))
}

/**
 * Increasing lexicographical order: Given two integer arrays of equal length, say <a0, a1,...> and <b0, b1,...>, the
 * first one is smaller than the second one for the lexicographical ordering, if ai < bi, for the first i where ai and
 * bi differ.
 *
 * Brute force: A brute force approach might be to find all permutations of the input array, sort them according to the
 * lexicographical order, then find the successor of the input permutation in that ordering. Apart from the enormous
 * space and time complexity this entails, simply computing all permutations of length n is a nontrivial problem;
 * see Problem 15.4
 *
 * General algo for computing the next array is as follows
 * 1. Find k such that p[k] < p[k+1] and entries after index k appear in decreasing order.
 * 2. Find the smallest p[l] such that p[l] > p[k] (such an l must exist since p[k] < p[k+1]).
 * 3. Swap p[l] and p[k] (note that the sequence after position k remains in decreasing order).
 * 4. Reverse the sequence after position k
 *
 * TC: O(n) Each step is an iteration through an array. All that we use are a few local variables, so the additional SC
 * is O(1)
 */
fun nextPermutation(permutation: MutableList<Int>): List<Int> {
    var inversionPoint = permutation.lastIndex - 1
    while (inversionPoint >= 0 && permutation[inversionPoint] >= permutation[inversionPoint + 1]) {
        inversionPoint--
    }

    if (inversionPoint == -1) {
        return emptyList()
    }

    for (i in permutation.lastIndex downTo 0) {
        if (permutation[i] > permutation[inversionPoint]) {
            // Swap
            permutation[i] = permutation[inversionPoint].also {
                permutation[inversionPoint] = permutation[i]
            }
            break
        }
    }

    permutation.subList(inversionPoint + 1, permutation.size).reverse()

    return permutation
}
