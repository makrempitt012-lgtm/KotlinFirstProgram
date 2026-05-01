fun main(args: Array<String>) {
    val s = "Rhinopotamus"

    println(s.startsWith("rhin"))
    println(s.endsWith("tamus"))
    println(s.contains("pot"))

    var strJava = "Java is the best!"
    strJava = strJava.replace("Java", "Kotlin")

    println(strJava)
}