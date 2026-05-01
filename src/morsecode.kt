fun main(args: Array<String>) {
    val s = ".. -.-."
    var message = ""

    val alphabet = "abcdefghijklmnopqrstuvwxyz"
    val morse = arrayOf(".-", "-...", "-.-.")

    val characters = s.split(" ")

    for (m in characters) {
        val index = morse.indexOf(m)
        if (index != -1) {
            message += alphabet[index]
        }
    }

    println(message)
}