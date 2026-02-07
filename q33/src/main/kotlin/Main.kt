import kotlinx.coroutines.*

suspend fun load(): List<Int> {
    return coroutineScope {
        val a = async { 1 }
        val b = async { 2 }
        val c = async { 3 }

        listOf(
            a.await(),
            b.await(),
            c.await()
        )
    }
}

fun main() {
    runBlocking {
        val result = load()
        println(result)
    }
}
