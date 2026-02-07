fun String.isPalindrome(): Boolean {
    val text = this.lowercase()
    return text == text.reversed()
}

fun main() {
    println("Level".isPalindrome())
    println("Hello".isPalindrome())
}
