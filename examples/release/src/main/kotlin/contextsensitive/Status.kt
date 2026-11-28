package contextsensitive

enum class Status { OPEN, PAID, CANCELLED }

data class Order(val id: Long, val status: Status)

fun label(status: Status) = when (status) {
    OPEN -> "open"
    PAID -> "paid"
    CANCELLED -> "cancelled"
}

fun cancel(order: Order) = order.copy(status = CANCELLED)

fun isOpen(order: Order) = order.status == OPEN

fun main() {
    println(label(Status.PAID))
    println(cancel(Order(1, Status.OPEN)))
    println(isOpen(Order(2, Status.OPEN)))
}
