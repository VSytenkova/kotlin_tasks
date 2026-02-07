import kotlinx.coroutines.*

fun main() {
    runBlocking {
        val job = launch {
            repeat(10) {
                println("Working...")
                delay(500)
            }
        }

        delay(1500)
        job.cancel()
        println("Cancelled")
    }
}