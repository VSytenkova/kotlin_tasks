import kotlinx.coroutines.*

fun main() {
    runBlocking {
        launch {
            delay(1000)
            println("Task 1")
        }

        launch {
            delay(2000)
            println("Task 2")
        }

        launch {
            delay(3000)
            println("Task 3")
        }
    }
}
