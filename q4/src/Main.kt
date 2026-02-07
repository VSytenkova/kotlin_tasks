fun main() {
    val number = 5
    val result = factorial(number)
    println("Factorial of $number = $result")
}

fun factorial(n: Int): Int {
    if (n == 1) {
        return 1
    } else {
        return n * factorial(n - 1)
    }
}
