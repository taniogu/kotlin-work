import kotlin.math.roundToInt
import kotlin.system.exitProcess

fun main(args: Array<String>) {
    if (args.size != 3) {
        println("Error: please provide exactly three marks")
        exitProcess(1)
    }

    val mark1 = args[0].toDouble()
    val mark2 = args[1].toDouble()
    val mark3 = args[2].toDouble()

    val average = ((mark1 + mark2 + mark3) / 3).roundToInt()

    val grade = when (average) {
        in 70..100 -> "Distinction"
        in 40..69 -> "Pass"
        in 0..39 -> "Fail"
        else -> "Invalid average"
    }

    println("Average: $average")
    println("Grade: $grade")
}
