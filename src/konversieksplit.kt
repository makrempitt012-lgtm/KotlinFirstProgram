fun main(args: Array<String>) {
    val valInt: Int = 1

    val valSum: Long = 3L + valInt
    println("Implisit : " + valSum)

    val valLong: Long = valInt.toLong()
    println("Eksplisit : " + valLong)
}