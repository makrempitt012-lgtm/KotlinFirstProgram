fun main(args: Array<String>) {
    val s = "hello"
    var message = ""
    val shift = 1

    for (c in s) {
        var i = c.toInt()
        i += shift
        val char = i.toChar()
        message += char
    }

    println(message)
}