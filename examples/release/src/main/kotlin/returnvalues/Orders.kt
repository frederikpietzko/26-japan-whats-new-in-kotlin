@file:MustUseReturnValues

package returnvalues

enum class Status { OPEN, CANCELLED }

data class Order(val id: Long, val status: Status) {
    fun cancel(): Order = copy(status = Status.CANCELLED)
}

interface OrderRepository {
    fun save(order: Order)
}

fun handle(order: Order, repository: OrderRepository) {
    order.cancel()
    repository.save(order)
}

fun handleSuppressed(order: Order) {
    val _ = order.cancel()
}
