fun main(args: Array<String>) {
    if (args.size != 1) {
        println("Please provide the number of die sides.")
        return
    }

    val sides = args[0].toInt()
    println("You rolled: ${rollDie(sides)}")
}
