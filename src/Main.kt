fun main(args: Array<String>) {
    println("Welcome to calculator")

    println("Enter first number:")
    val a = readLine()!!.toDouble()

    println("Enter second number:")
    val b = readLine()!!.toDouble()

    val sum = a + b
    val difference = a - b
    val product = a * b
    val quotient = a / b

    println("Sum: $sum")
    println("Difference: $difference")
    println("Product: $product")
    println("Quotient: $quotient")
}