fun <T> myFilter(list: List<T>, condition: (T) -> Boolean): List<T> {
    val result = mutableListOf<T>()

    for (item in list) {
        if (condition(item)) {
            result.add(item)
        }
    }
    return result
}

fun main() {
    val numbers = listOf(1, 2, 3, 4)
    println(myFilter(numbers) { it % 2 == 0 })
}