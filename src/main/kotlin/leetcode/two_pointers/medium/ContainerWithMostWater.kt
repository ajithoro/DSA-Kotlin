package leetcode.two_pointers.medium

import kotlin.math.max
import kotlin.math.min

fun main() {
	println(maxArea(intArrayOf(1,8,6,2,5,4,8,3,7)))
	println(maxArea(intArrayOf(1, 1)))
}

/**
* TC: O(n)
* SC: O(1)
*/

fun maxArea(height: IntArray): Int {
	var left = 0
	var right = height.lastIndex
	var maxWater = 0

	while (left < right) {
		val currentWater = min(height[left], height[right]) * (right - left)
		maxWater = max(maxWater, currentWater)
		
		if (height[left] < height[right]) {
			left++
		} else if (height[left] > height[right]) {
			right--
		} else {
			left++
			right--
		}

	}
	
	return maxWater
}
