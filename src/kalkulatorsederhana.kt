fun main(args: Array<String>) {
    println("Masukkan angka pertama:")
    val a = readLine()!!.toDouble()

    println("Masukkan angka kedua:")
    val b = readLine()!!.toDouble()

    println("Tambah: ${a + b}")
    println("Kurang: ${a - b}")
    println("Kali: ${a * b}")
    println("Bagi: ${a / b}")
}