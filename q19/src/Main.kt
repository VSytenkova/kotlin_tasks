class Box<T> {
    private var item: T? = null

    fun put(value: T) {
        item = value
    }

    fun get(): T? {
        return item
    }
}

fun main() {
    val box = Box<String>()
    box.put("Hello")
    println(box.get())
}