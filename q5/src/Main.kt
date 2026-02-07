fun main() {
    var a = 0
    var b = 1

    for (i in 1..10) {
        print("$a ")
        val next = a + b
        a = b
        b = next
    }
}