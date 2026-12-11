fun main(args: Array<String>) {
    val result = if (args.isEmpty()) {
        rollDie()
    } else {
        rollDie(args[0].toInt())
    }

    println("You rolled: $result")
}
