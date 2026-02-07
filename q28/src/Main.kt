fun main() {
    val numbers = listOf(1, 2, 3, 4)

    val result = numbers.fold(1) { acc, n ->
        acc * n
    }

    println(result)
}