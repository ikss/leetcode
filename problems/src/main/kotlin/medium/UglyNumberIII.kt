package medium

/**
 * An ugly number is a positive integer that is divisible by a, b, or c.
 *
 * Given four integers n, a, b, and c, return the nth ugly number.
 *
 * [URL](https://leetcode.com/problems/ugly-number-iii/)
 */
object UglyNumberIII {
    fun nthUglyNumber(n: Int, a: Int, b: Int, c: Int): Int {
        // Precompute four LCMs so each evaluation of f(x) takes O(1) time.
        val lab = lcm(a.toLong(), b.toLong())
        val lac = lcm(a.toLong(), c.toLong())
        val lbc = lcm(b.toLong(), c.toLong())
        val labc = lcm(lab, c.toLong())

        // Binary search for the smallest x with f(x) >= n, the n-th ugly number.
        var lo: Long = 1
        var hi = 2000000000L
        while (lo < hi) {
            val mid = lo + (hi - lo) / 2
            if (countUgly(mid, a.toLong(), b.toLong(), c.toLong(), lab, lac, lbc, labc) >= n) {
                hi = mid
            } else {
                lo = mid + 1
            }
        }
        return lo.toInt()
    }

    // Inclusion-exclusion: count the ugly numbers in [1, x].
    private fun countUgly(
        x: Long,
        a: Long,
        b: Long,
        c: Long,
        lab: Long,
        lac: Long,
        lbc: Long,
        labc: Long,
    ): Long {
        return x / a + x / b + x / c - x / lab - x / lac - x / lbc + x / labc
    }

    private fun lcm(x: Long, y: Long): Long {
        return (x / gcd(x, y)) * y
    }

    private fun gcd(x: Long, y: Long): Long {
        var x = x
        var y = y
        while (y != 0L) {
            val temp = y
            y = x % y
            x = temp
        }
        return x
    }
}