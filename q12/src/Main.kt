fun main() {
    val numbers = listOf(1, 2, 3, 4, 5, 6, 7)

    val result = numbers
        .filter { it % 2 != 0 }
        .sortedByDescending { it }

    println(result)
}