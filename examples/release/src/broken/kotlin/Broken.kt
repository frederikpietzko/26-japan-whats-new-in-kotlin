package broken

import catalog.Catalog
import java.math.BigDecimal
import java.util.Currency
import values.Money
import lombok.Builder




fun positionalValue(a: Money) {
    val (amount, currency) = a
}

@Builder
class Robot(val model: String, var batteryLevel: Int)

data class Point(val x: Double, val y: Double)
data class Vector(val x: Double, val y: Double)

fun strict(v: Vector, p: Point) = v == p

data class Price(val amount: BigDecimal, val currency: Currency) {
    companion {
        val Zero = Price(BigDecimal.ZERO, Currency.getInstance("EUR"))
    }
}

data class User(val username: String, val email: String)

fun swapped(user: User) {
    val (email, username) = user
    println(email + username)
}

fun brackets(user: User) {
    val [username, email] = user
    println(email + username)
}
