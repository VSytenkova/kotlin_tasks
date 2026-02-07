import kotlin.reflect.full.memberProperties
import kotlin.reflect.full.findAnnotation

@Target(AnnotationTarget.PROPERTY)
annotation class Serializable

data class User(
    @Serializable val name: String,
    val age: Int,
    @Serializable val email: String
)

fun main() {
    val user = User("Steve", 20, "steve@mail.com")

    user::class.memberProperties.forEach { prop ->
        if (prop.findAnnotation<Serializable>() != null) {
            println(prop.name)
        }
    }
}
