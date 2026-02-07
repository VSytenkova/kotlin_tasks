fun main() {
    val sentences = listOf("Hello world", "Kotlin is fun")

    val words = sentences.flatMap { it.split(" ") }

    println(words)
}