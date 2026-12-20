package easy

/**
 * You are given an integer array nums. The range of a subarray of nums is the difference
 * between the largest and smallest element in the subarray.
 *
 * Return the sum of all subarray ranges of nums.
 *
 * A subarray is a contiguous non-empty sequence of elements within an array.
 *
 * [URL](https://leetcode.com/problems/sum-of-subarray-ranges/)
 */
object SumOfSubarrayRanges {
    fun subArrayRanges(nums: IntArray): Long {
        var result = 0L

        for (i in 0 until nums.size) {
            var min = nums[i]
            var max = nums[i]

            for (j in i + 1 until nums.size) {
                min = minOf(min, nums[j])
                max = maxOf(max, nums[j])

                result += max - min
            }
        }

        return result
    }
}
