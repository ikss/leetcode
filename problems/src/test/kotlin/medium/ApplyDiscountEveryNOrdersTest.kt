package medium

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ApplyDiscountEveryNOrdersTest {
    @Test
    fun test1() {
        val n = 3
        val discount = 50
        val products = intArrayOf(1, 2, 3, 4, 5, 6, 7)
        val prices = intArrayOf(100, 200, 300, 400, 300, 200, 100)
        val cashier = ApplyDiscountEveryNOrders.Cashier(n, discount, products, prices)
        val d = 0.00001
        assertEquals(500.0, cashier.getBill(intArrayOf(1, 2), intArrayOf(1, 2)), d)
        assertEquals(4000.0, cashier.getBill(intArrayOf(3, 7), intArrayOf(10, 10)), d)
        assertEquals(800.0, cashier.getBill(intArrayOf(1, 2, 3, 4, 5, 6, 7), intArrayOf(1, 1, 1, 1, 1, 1, 1)), d)
        assertEquals(4000.0, cashier.getBill(intArrayOf(4), intArrayOf(10)), d)
        assertEquals(4000.0, cashier.getBill(intArrayOf(7, 3), intArrayOf(10, 10)), d)
        assertEquals(7350.0, cashier.getBill(intArrayOf(7, 5, 3, 1, 6, 4, 2), intArrayOf(10, 10, 10, 9, 9, 9, 7)), d)
        assertEquals(2500.0, cashier.getBill(intArrayOf(2, 3, 5), intArrayOf(5, 3, 2)), d)
    }
}