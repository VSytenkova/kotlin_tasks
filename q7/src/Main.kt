fun main() {
    val price = 100.0
    val result = applyDiscount(price) { p -> p * 0.9 }
    println("Final price: $result")
}

fun applyDiscount(price: Double, discount: (Double) -> Double): Double {
    return discount(price)
}