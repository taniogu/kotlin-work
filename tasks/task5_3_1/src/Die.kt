import kotlin.random.Random

fun rollDie(sides: Int = 6): Int {
    require(sides >= 1) { "A die must have at least one side." }
    return Random.nextInt(1, sides + 1)
}
