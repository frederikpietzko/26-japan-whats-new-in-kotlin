package contexts

class CurrentUser(val id: Long, val canOrder: Boolean)
class Cart(val lines: List<String>)
class Order(val owner: Long, val lines: List<String>)

context(user: CurrentUser)
fun placeOrder(cart: Cart): Order {
    require(user.canOrder)
    return Order(owner = user.id, lines = cart.lines)
}

fun checkout(currentUser: CurrentUser, cart: Cart): Order =
    context(currentUser) {
        placeOrder(cart)
    }

fun checkoutExplicit(currentUser: CurrentUser, cart: Cart): Order =
    placeOrder(cart, user = currentUser)
