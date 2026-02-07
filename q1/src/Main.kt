fun main() {
    println("Print number:")
    val input = readLine()
    val number = input?.toIntOrNull()
    if (number == null) {
        println("Invalid input")
        return
    }

    val result = prime(number)
    when (result) {
        true -> println("Number $number is a prime number")
        false -> println("Number $number is not a prime number")
    }
}

fun prime(number: Int) : Boolean {
    var result = 0;
    for (i in 1 until number){
        if (number % i == 0) result++;
    }
    when (result){
        1 -> return true
        else -> return false
    }
}