class HTML {
    private val body = Body()

    fun body(block: Body.() -> Unit) {
        body.block()
    }

    override fun toString(): String {
        return "<html>\n$body</html>"
    }
}

class Body {
    private val paragraphs = mutableListOf<String>()

    fun p(text: String) {
        paragraphs.add("<p>$text</p>")
    }

    override fun toString(): String {
        return "<body>\n" +
                paragraphs.joinToString("\n") +
                "\n</body>"
    }
}

fun html(block: HTML.() -> Unit): HTML {
    val html = HTML()
    html.block()
    return html
}

fun main() {
    val page = html {
        body {
            p("Hello DSL")
            p("Kotlin is cool")
        }
    }

    println(page)
}