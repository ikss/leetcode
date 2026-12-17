package easy

/**
 * You are given an integer array nums.
 *
 * A subarray is arithmetic if the difference between consecutive elements in the subarray is constant.
 *
 * You can replace at most one element in nums with any integer. Then, you select an arithmetic subarray from nums.
 *
 * Return an integer denoting the maximum length of the arithmetic subarray you can select.
 *
 * [URL](https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/)
 */
object LongestArithmeticSequenceAfterChangingAtMostOneElement {
    private enum class EditState {
        UNEDITED, EDITED_LAST, EDITED_EARLIER
    }

    fun longestArithmetic(nums: IntArray): Int {
        if (nums.size <= 2) return nums.size

        var best = 2
        var previous = hashMapOf<Pair<Long, EditState>, Int>()

        for (i in 1 until nums.size) {
            val step = nums[i].toLong() - nums[i - 1]
            val current = hashMapOf((step to EditState.UNEDITED) to 2)

            fun keep(diff: Long, state: EditState, length: Int) {
                val key = diff to state
                current[key] = maxOf(current[key] ?: 0, length)
            }

            if (i >= 2) {
                val gap = nums[i].toLong() - nums[i - 2]

                // Start a triple by editing its first or middle element.
                keep(step, EditState.EDITED_EARLIER, 3)
                if (gap % 2L == 0L) {
                    keep(gap / 2, EditState.EDITED_EARLIER, 3)
                }

                for ((key, length) in previous) {
                    val (diff, state) = key
                    when (state) {
                        EditState.UNEDITED -> {
                            val next = if (diff == step) EditState.UNEDITED
                            else EditState.EDITED_LAST
                            keep(diff, next, length + 1)
                        }
                        EditState.EDITED_LAST -> {
                            if (gap == 2L * diff) {
                                keep(diff, EditState.EDITED_EARLIER, length + 1)
                            }
                        }
                        EditState.EDITED_EARLIER -> {
                            if (diff == step) {
                                keep(diff, EditState.EDITED_EARLIER, length + 1)
                            }
                        }
                    }
                }
            }

            best = maxOf(best, current.values.max())
            previous = current
        }

        return best
    }
}
