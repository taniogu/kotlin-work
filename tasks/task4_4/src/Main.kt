fun main(args: Array<String>) {
    if (args.size != 3) {
        println("Please provide starting temperature, maximum temperature and increment.")
        return
    }

    val start = args[0].toDouble()
    val maximum = args[1].toDouble()
    val increment = args[2].toDouble()

    if (increment <= 0 || start > maximum) {
        println("Invalid temperature range or increment.")
        return
    }

    println("Celsius     Fahrenheit")

    var celsius = start

    while (celsius <= maximum) {
        val fahrenheit = (celsius * 9 / 5) + 32
        println("%7.1f     %10.1f".format(celsius, fahrenheit))
        celsius += increment
    }
}
