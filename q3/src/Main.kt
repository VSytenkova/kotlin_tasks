class Person(val name: String, val age: Int)

fun main() {
    val person = Person("Steve", 20)

    println("Name: ${person.name}")
    println("Age: ${person.age}")
}