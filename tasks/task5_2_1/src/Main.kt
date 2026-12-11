fun main(args: Array<String>) {
    if (args.size != 1) {
        println("Please provide a circle radius.")
        return
    }

    val radius = args[0].toDouble()

    println("Area: %.4f".format(circleArea(radius)))
    println("Perimeter: %.4f".format(circlePerimeter(radius)))
}
