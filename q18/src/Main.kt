fun <T> printList(list: List<T>) {
    for (item in list) {
        println(item)
    }
}

fun main() {
    printList(listOf(1, 2, 3))
    printList(listOf("A", "B", "C"))
}