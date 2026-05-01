fun main(args: Array<String>) {
    var s = "Hello World"
    s = s.lowercase()

    var vowelCount = 0
    var consonantCount = 0

    val vowels = "aeiou"
    val consonants = "bcdfghjklmnpqrstvwxyz"

    for (c in s) {
        if (vowels.contains(c)) vowelCount++
        else if (consonants.contains(c)) consonantCount++
    }

    println("Vowel: $vowelCount")
    println("Consonant: $consonantCount")
}