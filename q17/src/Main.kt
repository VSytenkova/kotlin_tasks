interface Drawable {
    fun draw()
}

class Circle : Drawable {
    override fun draw() {
        println("Drawing a circle")
    }
}

class Square : Drawable {
    override fun draw() {
        println("Drawing a square")
    }
}

fun main() {
    val circle = Circle()
    val square = Square()

    circle.draw()
    square.draw()
}