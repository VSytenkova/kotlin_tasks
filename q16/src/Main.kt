data class Book(val title: String, val author: String, val price: Double)

fun main() {
    val books = listOf(
        Book("Book A", "Author 1", 15.0),
        Book("Book B", "Author 2", 25.0),
        Book("Book C", "Author 3", 10.0)
    )

    val cheapBooks = books.filter { it.price < 20 }

    println(cheapBooks)
}