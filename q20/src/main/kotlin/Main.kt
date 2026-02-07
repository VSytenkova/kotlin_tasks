import kotlinx.coroutines.*

fun main() {
    runBlocking {
        val result1 = async { getData1() }
        val result2 = async { getData2() }

        val combined = result1.await() + result2.await()
        println(combined)
    }
}

suspend fun getData1(): String {
    delay(1000)
    return "Hello "
}

suspend fun getData2(): String {
    delay(1000)
    return "world!"
}
