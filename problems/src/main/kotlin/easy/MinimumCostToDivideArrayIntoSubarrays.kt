package easy


/**
 * You are given two integer arrays, nums and cost, of the same size, and an integer k.
 *
 * You can divide nums into subarrays. The cost of the ith subarray consisting of elements `nums[l..r]` is:
 * `(nums[0] + nums[1] + ... + nums[r] + k * i) * (cost[l] + cost[l + 1] + ... + cost[r])`.
 *
 * Note that i represents the order of the subarray: 1 for the first subarray, 2 for the second, and so on.
 *
 * Return the minimum total cost possible from any valid division.
 *
 * [URL](https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/)
 */
object MinimumCostToDivideArrayIntoSubarrays {

    fun minimumCost(nums: IntArray, cost: IntArray, k: Int): Long {
        val n = nums.size
        val prefixNums = LongArray(n + 1)
        val prefixCosts = LongArray(n + 1)
        for (i in 0 until n) {
            prefixNums[i + 1] = prefixNums[i] + nums[i]
            prefixCosts[i + 1] = prefixCosts[i] + cost[i]
        }

        val sums = LongArray(n + 1) { Long.MAX_VALUE }
        sums[0] = 0L
        val k = k.toLong()

        for (end in 1..n) {
            for (start in 0..<end) {
                val prefixDiff = prefixCosts[end] - prefixCosts[start]
                val value = sums[start] + prefixNums[end] * prefixDiff + k * (prefixCosts[n] - prefixCosts[start])
                sums[end] = minOf(sums[end], value)
            }
        }
        return sums[n]
    }
}
