package broken

import catalog.Catalog
import java.math.BigDecimal
import values.Money

fun mutableProducts() {
    val products: MutableList<String> = Catalog.products()
    products.add("Spring")
}

fun identity(a: Money, b: Money) = a === b

fun copy(a: Money) = a.copy(amount = BigDecimal.ONE)
