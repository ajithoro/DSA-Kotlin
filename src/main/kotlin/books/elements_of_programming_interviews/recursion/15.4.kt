package books.elements_of_programming_interviews.recursion

import books.elements_of_programming_interviews.arrays.nextPermutation

fun main() {
    println(permutations(mutableListOf(4, 1, 2, 3)))
    println(permutations(mutableListOf(1, 2, 3)))
    println(permutationsImproved(mutableListOf(2, 1, 4 ,3)))
    println(permutationsImproved(mutableListOf(2, 1 ,3)))
}

/**
 * Generate all permutations of an array of distinct integers. No permutation of that array may appear more than once.
 *
 * Hint: How many possible values are there for the first element?
 *
 * Brute force: Let the input array be A of length n. A brute force approach would be to enumerate all arrays of length
 * n whose entries are from A, and check each such array for being a permutation. This permutation can be performed
 * recursively, e.g., enumerate all arrays of length n-1 whose entries are from A, and then for each array, consider the
 * n arrays of length n which is formed by adding a single entry to the end of that array. Since the number of possible
 * arrays is n^n, the TC and SC are staggering.
 *
 * A better approach is to recognize that once a value has been chosen for an entry, we do not want to repeat it.
 * Specifically, every permutation of A begins with one of A[0],A[1],...,A[n-1]. The idea is to generate all permutations
 * that begin with A[0], then all permutation that begins with A[1], and so on. Computing all permutations beginning with
 * A[0] entails computing all permutations of A[1,n-1], which suggests the use of recursion. To compute all permutations
 * beginning with A[1] we swap A[0] with A[1] and compute all permutations of the updated A[1,n-1]. We then restore the
 * original state before embarking on computing all permutations beginning with A[2], and so on.
 *
 * The TC is determined by the number of recursive calls, since within each function the time spent is O(1), not including
 * the time in the sub-calls. The number of function calls, C(n) satisfies the recurrence
 *  C(n) = 1 + nC(n-1) for n>=1, with C(0) = 1.
 *  Expanding this we see
 *  C(n) = 1 + n + n(n-1) + n(n-1)(n-2) + ... + n! = n!(1/n!+1/(n-1)!+1/(n-2)!+...+ 1/1!).
 *  The sum (1+1/1!+1/2!+...+1/n!) tends to Euler's number e, so C(n) tends to (e-1)n!, i.e., O(n!).
 *  The TC T(n) is O(n*n!), since we do O(n) computation per call outside of the recursive calls.
 */
private fun permutations(inputList: MutableList<Int>): List<List<Int>> {
    val resultList: MutableList<MutableList<Int>> = mutableListOf()
    directPermutations(0, inputList, resultList)
    return resultList
}

private fun directPermutations(
    index: Int,
    inputList: MutableList<Int>,
    resultList: MutableList<MutableList<Int>>
) {
    if (index == inputList.lastIndex) {
        resultList.add(inputList.toMutableList())
        return
    }
    // Try every possibility for A[i]
    for (j in index..inputList.lastIndex) {
        inputList[index] = inputList[j].also {
            inputList[j] = inputList[index]
        }
        // Generate all permutations for inputLis.subLis(index + 1, inputList.size)
        directPermutations(index + 1, inputList, resultList)
        inputList[index] = inputList[j].also {
            inputList[j] = inputList[index]
        }
    }
}

/**
 * Now we describe a qualitatively different algo for this problem. In Solution 15.11, we showed how to efficiently
 * compute the permutation that follows a given permutation. We can extend that algorithm to solve the current problem.
 * The idea is that the n distinct entries in the array can be mapped to 1,2,3,..., with 1 corresponding to the
 * smallest entry.
 *
 * TC: O(n*n!), since there are n! permutations and we spend O(n) time to store each one.
 */

private fun permutationsImproved(inputList: MutableList<Int>): List<List<Int>> {
    val resultList: MutableList<List<Int>> = mutableListOf()
    // Generate the first permutation in dictionary order
    var tempList = inputList.sorted()
    do {
        resultList.add(tempList)
        tempList = nextPermutation(tempList.toMutableList())
    } while (tempList.isNotEmpty())
    return resultList
}
