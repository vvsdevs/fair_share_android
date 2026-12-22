package io.androai.fairshare

import org.junit.Assert.assertEquals
import org.junit.Test

class SplitTest {
    @Test fun decimals() {
        assertEquals(5L, toPaise(".05"))
        assertEquals(120L, toPaise("1.2"))
        assertEquals(0L, toPaise(""))
        assertEquals(900L, toPaise("9."))
    }
    @Test fun halfUp() = assertEquals(1L, Split(5,10,2).tip)
    @Test fun uneven() = assertEquals(listOf(1 to 3334L, 2 to 3333L), Split(10000,0,3).shares)
    @Test fun exact() = assertEquals(listOf(4 to 49500L), Split(180000,10,4).shares)
    @Test fun totals() {
        for (n in 1..99) for (rate in 0..100) for (amount in listOf(0L,1L,9999L,99999999999L)) {
            val split = Split(amount, rate, n)
            assertEquals(split.total, split.shares.sumOf { it.first * it.second })
            assertEquals(n, split.shares.sumOf { it.first })
        }
    }
}