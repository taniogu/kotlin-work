// Task 5.3.2: main program
fun main(args: Array<String>) {
    if (args.size != 1) {
        println("Please provide a dice specification, e.g. 3d6")
        return
    }

    val parts = args[0].lowercase().split("d")

    if (parts.size != 2) {
        println("Invalid dice specification")
        return
    }

    val number = parts[0].toInt()
    val sides = parts[1].toInt()

    val total = rollDice(number, sides)

    println("Total: $total")
}
