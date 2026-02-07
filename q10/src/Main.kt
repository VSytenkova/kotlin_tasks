fun main() {
    val numbers = listOf(3, 7, 1, 9, 4)

    val max = numbers.maxOrNull()
    val min = numbers.minOrNull()

    println("Max: $max")
    println("Min: $min")
}