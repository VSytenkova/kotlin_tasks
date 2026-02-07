interface Driver {
    fun drive()
}

class HumanDriver : Driver {
    override fun drive() {
        println("Human is driving")
    }
}

class Car(driver: Driver) : Driver by driver

fun main() {
    val car = Car(HumanDriver())
    car.drive()
}
