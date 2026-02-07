val text: String by lazy {
    println("Initialized")
    "Hello Kotlin"
}

fun main() {
    println(text)
    println(text)
}