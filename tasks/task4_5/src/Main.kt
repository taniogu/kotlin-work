import kotlin.system.exitProcess

fun main(args: Array<String>) {
    if (args.size != 1) {
        println("Please provide one integer limit.")
        exitProcess(1)
    }

    val limit = args[0].toInt()
    var sum = 0L

    for (number in 1..limit) {
        if (number % 2 != 0) {
            sum += number
        }
    }

    println("Sum of odd numbers: $sum")
}
