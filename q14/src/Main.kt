fun printText(text: String?) {
    if (text.isNullOrBlank()) {
        println("Empty")
    } else {
        println(text)
    }
}

fun main() {
    printText(null)
    printText("")
    printText("Hello")
}