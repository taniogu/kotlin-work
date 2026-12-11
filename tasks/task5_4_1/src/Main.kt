// Task 5.4.1: main program
fun main() {
    val words = listOf(
        "Hello",
        "This is a longer sentence",
        "University of Leeds",
        "Kotlin"
    )

    for (word in words) {
        println("\"$word\" is too long: ${word.isTooLong()}")
    }
}
