package companions

import java.math.BigDecimal
import java.util.Currency
import java.util.UUID

val EUR: Currency = Currency.getInstance("EUR")

data class Money(val amount: BigDecimal, val currency: Currency) {
    companion {
        val Zero = Money(BigDecimal.ZERO, EUR)
        fun euros(amount: String) = Money(BigDecimal(amount), EUR)
    }
}

data class MoneyBefore(val amount: BigDecimal, val currency: Currency) {
    companion object {
        val Zero = MoneyBefore(BigDecimal.ZERO, EUR)
        fun euros(amount: String) = MoneyBefore(BigDecimal(amount), EUR)
    }
}

companion val UUID.Nil: UUID get() = UUID(0, 0)

companion fun UUID.v7(): UUID = UUID.randomUUID()

fun main() {
    println(Money.Zero)
    println(Money.euros("10.00"))
    println(UUID.Nil)
    println(UUID.v7())
}
