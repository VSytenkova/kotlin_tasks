fun sumList(numbers: List<Int>?): Int {
    if (numbers == null) {
        return 0
    }
    return numbers.sum()
}

fun main() {
    println(sumList(null))
    println(sumList(listOf(1, 2, 3)))
}