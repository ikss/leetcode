package medium

/**
 * You are given a 0-indexed string hamsters where `hamsters[i]` is either:
 * * 'H' indicating that there is a hamster at index i, or
 * * '.' indicating that index i is empty.
 *
 * You will add some number of food buckets at the empty indices in order to feed the hamsters.
 * A hamster can be fed if there is at least one food bucket to its left or to its right.
 * More formally, a hamster at index i can be fed if you place a food bucket at index i - 1 and/or at index i + 1.
 *
 * Return the minimum number of food buckets you should pl
 *
 * [URL](https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/)
 */
object MinimumNumberOfFoodBucketsToFeedTheHamsters {
    fun minimumBuckets(hamsters: String): Int {
        var buckets = 0
        var lastBucket = -2

        for (i in hamsters.indices) {
            if (hamsters[i] != 'H') continue

            val left = hamsters.getOrNull(i - 1)
            lastBucket = when {
                lastBucket == i - 1 || left == 'B' -> continue
                hamsters.getOrNull(i + 1) == '.' -> i + 1
                left == '.' -> i - 1
                else -> return -1
            }

            buckets++
        }

        return buckets
    }
}
