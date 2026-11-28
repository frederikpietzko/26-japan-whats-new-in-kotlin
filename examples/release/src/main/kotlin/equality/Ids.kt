package equality

data class UserId(val value: Long)
data class OrderId(val value: Long)

class User(val id: UserId)
class Order(val id: OrderId, val ownerId: UserId)

fun refund(order: Order) = println("refunded ${order.id}")

fun refundOwn(order: Order, user: User) {
    if (order.id == user.id) {
        refund(order)
    }
}

fun refundOwnFixed(order: Order, user: User) {
    if (order.ownerId == user.id) {
        refund(order)
    }
}
