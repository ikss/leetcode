package medium

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class MinimumNumberOfFoodBucketsToFeedTheHamstersTest {
    @Test
    fun test1() {
        val hamsters = "H..H"
        val expected = 2

        assertEquals(expected, MinimumNumberOfFoodBucketsToFeedTheHamsters.minimumBuckets(hamsters))
    }

    @Test
    fun test2() {
        val hamsters = ".H.H."
        val expected = 1

        assertEquals(expected, MinimumNumberOfFoodBucketsToFeedTheHamsters.minimumBuckets(hamsters))
    }

    @Test
    fun test3() {
        val hamsters = ".HHH."
        val expected = -1

        assertEquals(expected, MinimumNumberOfFoodBucketsToFeedTheHamsters.minimumBuckets(hamsters))
    }
}