package io.androai.fairshare

import java.util.Locale

// All monetary values are paise. Give the remainder to the first few people.
data class Split(val bill: Long, val percent: Int, val people: Int) {
    init {
        require(bill in 0..99_999_999_999L && percent in 0..100 && people in 1..99)
    }
    val tip = (bill * percent + 50) / 100
    val total = bill + tip
    val each = total / people
    val extra = (total % people).toInt()
    val shares = if (extra == 0) listOf(people to each)
        else listOf(extra to each + 1, people - extra to each)
}

fun money(paise: Long) = String.format(Locale.US, "₹%,d.%02d", paise / 100, paise % 100)
fun toPaise(input: String): Long {
    val rupees = input.substringBefore('.').toLongOrNull() ?: 0L
    return rupees * 100 + input.substringAfter('.', "").padEnd(2, '0').toLong()
}