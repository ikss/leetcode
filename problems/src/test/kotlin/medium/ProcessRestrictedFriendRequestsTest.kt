package medium

import org.junit.jupiter.api.Assertions.assertArrayEquals
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ProcessRestrictedFriendRequestsTest {
    @Test
    fun test1() {
        val n = 3
        val restrictions = arrayOf(intArrayOf(0, 1))
        val requests = arrayOf(intArrayOf(0, 2), intArrayOf(2, 1))
        val expected = booleanArrayOf(true, false)

        assertArrayEquals(expected, ProcessRestrictedFriendRequests.friendRequests(n, restrictions, requests))
    }

    @Test
    fun test2() {
        val n = 5
        val restrictions = arrayOf(intArrayOf(0, 1), intArrayOf(1, 2), intArrayOf(2, 3))
        val requests = arrayOf(intArrayOf(0, 4), intArrayOf(1, 2), intArrayOf(3, 1), intArrayOf(3, 4))
        val expected = booleanArrayOf(true, false, true, false)

        assertArrayEquals(expected, ProcessRestrictedFriendRequests.friendRequests(n, restrictions, requests))
    }


}