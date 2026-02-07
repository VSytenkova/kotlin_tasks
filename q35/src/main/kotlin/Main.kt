import kotlin.reflect.KProperty1
import kotlin.reflect.full.memberProperties

data class Book(val title: String, val price: Double)

fun printProperties(obj: Any) {
    obj::class.memberProperties.forEach { prop ->
        @Suppress("UNCHECKED_CAST")
        val property = prop as KProperty1<Any, *>

        println("${property.name} = ${property.get(obj)}")
    }
}

fun main() {
    printProperties(Book("Kotlin Basics", 15.99))
}