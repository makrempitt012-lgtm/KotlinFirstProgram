fun main(args: Array<String>) {

    // Character occurrence in a sentence analysis
    // String yang akan dianalisis
    var s = """A programmer gets stuck in the shower because the instructions on the shampoo were:
Lather, Wash, and Repeat."""

    println(s)

    // Ubah ke huruf kecil semua
    s = s.lowercase()

    // Inisialisasi counter
    var vowelCount = 0
    var consonantCount = 0

    // Definisi huruf vokal & konsonan
    val vowels = "aeiouy"
    val consonants = "bcdfghjklmnpqrstvwxz"

    // Loop utama
    for (c in s) {
        if (vowels.contains(c)) {
            vowelCount++
        } else if (consonants.contains(c)) {
            consonantCount++
        }
    }

    // Output
    println("Vowels: $vowelCount")
    println("Consonants: $consonantCount")
    println("Other characters: ${s.length - (vowelCount + consonantCount)}")
}