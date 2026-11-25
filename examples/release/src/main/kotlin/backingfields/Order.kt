package backingfields

data class OrderLine(val sku: String, val quantity: Int)

class OrderBefore {
    private val _lines = mutableListOf<OrderLine>()
    val lines: List<OrderLine> get() = _lines

    fun add(line: OrderLine) {
        _lines += line
    }
}

class Order {
    val lines: List<OrderLine>
        field = mutableListOf()

    fun add(line: OrderLine) {
        lines += line
    }
}
