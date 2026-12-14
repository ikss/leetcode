package hard

/**
 * A farmer has a rectangular grid of land with m rows and n columns that can be divided into unit cells. Each cell is
 * either fertile (represented by a 1) or barren (represented by a 0). All cells outside the grid are considered barren.
 *
 * A pyramidal plot of land can be defined as a set of cells with the following criteria:
 *
 * 1. The number of cells in the set has to be greater than 1 and all cells must be fertile.
 * 2. The apex of a pyramid is the topmost cell of the pyramid. The height of a pyramid is the number of rows it covers.
 * Let (r, c) be the apex of the pyramid, and its height be h. Then, the plot comprises of cells (i, j) where
 * r <= i <= r + h - 1 and c - (i - r) <= j <= c + (i - r).
 *
 * An inverse pyramidal plot of land can be defined as a set of cells with similar criteria:
 * 1. The number of cells in the set has to be greater than 1 and all cells must be fertile.
 * 2. The apex of an inverse pyramid is the bottommost cell of the inverse pyramid. The height of an inverse pyramid is
 * the number of rows it covers. Let (r, c) be the apex of the pyramid, and its height be h.
 * Then, the plot comprises of cells (i, j) where r - h + 1 <= i <= r and c - (r - i) <= j <= c + (r - i).
 *
 * Given a 0-indexed m x n binary matrix grid representing the farmland, return the total number of pyramidal and
 * inverse pyramidal plots that can be found in grid.
 *
 * [URL](https://leetcode.com/problems/count-fertile-pyramids-in-a-land/)
 */
object CountFertilePyramidsInALand {
    fun countPyramids(grid: Array<IntArray>): Int {
        val rows = grid.size
        val cols = grid[0].size
        val prefixSum = Array(rows) { IntArray(cols) }

        for (r in grid.indices) {
            for (c in grid[0].indices) {
                prefixSum[r][c] = prefixSum[r].getOrElse(c - 1) { 0 } + grid[r][c]
            }
        }

        var result = 0

        for (r in 0 until rows - 1) {
            for (c in 1 until cols - 1) {
                if (grid[r][c] == 1) {
                    result += countPyramids(grid, prefixSum, r, c, 1)
                }
            }
        }

        for (r in rows - 1 downTo 1) {
            for (c in 1 until cols - 1) {
                if (grid[r][c] == 1) {
                    result += countPyramids(grid, prefixSum, r, c, -1)
                }
            }
        }

        return result
    }

    private fun countPyramids(grid: Array<IntArray>, prefixSum: Array<IntArray>, r: Int, c: Int, delta: Int): Int {
        var level = 1
        var pyramids = 0

        while (r + level * delta in grid.indices && c - level >= 0 && c + level < grid[0].size) {
            if (prefixSum[r + level * delta][c + level] - prefixSum[r + level * delta].getOrElse(c - level - 1) { 0 } != level * 2 + 1) {
                break
            }
            pyramids++
            level++
        }


        return pyramids
    }
}