import kotlinx.coroutines.*

suspend fun fetchData(): String {
    repeat(3) { attempt ->
        try {
            println("Attempt ${attempt + 1}")
            delay(500)

            if (attempt < 2) {
                throw Exception("Failed")
            }

            return "Success"
        } catch (e: Exception) {
            println("Error, retrying...")
            delay(500)
        }
    }
    return "Failed after 3 attempts"
}

fun main() {
    runBlocking {
        val result = fetchData()
        println(result)
    }
}
