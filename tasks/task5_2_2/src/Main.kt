fun grade(mark: Int) = when (mark) {
    in 70..100 -> "Distinction"
    in 40..69 -> "Pass"
    in 0..39 -> "Fail"
    else -> "Invalid mark"
}

fun main(args: Array<String>) {
    for (argument in args) {
        val mark = argument.toInt()
        println("$mark: ${grade(mark)}")
    }
}
