// Task 5.3.2: rollDice() function
import kotlin.random.Random

fun rollDice(number: Int = 1, sides: Int = 6): Int {
    var total = 0

    repeat(number) {
        total += Random.nextInt(1, sides + 1)
    }

    return total
}
