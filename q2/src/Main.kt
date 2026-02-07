fun main() {
    println("Print text:")
    val input = readLine()

    val result = getLength(input)

    println("Result: $result")
}

fun getLength(text: String?): Int {
    if (text == null) {
        return -1
    } else {
        return text.length
    }
}