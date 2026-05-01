fun main(args: Array<String>) {
    var charA: Char = 'A'

    println(charA.isUpperCase())
    println(charA.isLowerCase())
    println(charA.isDigit())
    println(charA.lowercaseChar()) // <-- perbaikan di sini

    val strA: String = charA.toString()
    println("String = " + strA)
}