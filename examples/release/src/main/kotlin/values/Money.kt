package values

import java.math.BigDecimal
import java.util.Currency

value class Money(val amount: BigDecimal, val currency: Currency)

sealed interface PaymentResult
value class Paid(val receipt: String) : PaymentResult
value object Declined : PaymentResult

fun describe(result: PaymentResult): String = when (result) {
    is Paid -> "paid: ${result.receipt}"
    Declined -> "declined"
}

fun main() {
    val a = Money(BigDecimal("10.00"), Currency.getInstance("EUR"))
    val b = Money(BigDecimal("10.00"), Currency.getInstance("EUR"))
    println(a == b)
    println(a)
    (val amount, val currency) = a
    println("$amount $currency")
}
