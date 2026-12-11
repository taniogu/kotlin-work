fun main() {
    println("PIZZA MENU")
    println()
    println("(a) Margherita")
    println("(b) Quattro Stagioni")
    println("(c) Seafood")
    println("(d) Hawaiian")
    println()
    print("Choose your pizza (a-d): ")

    val choice = readln().lowercase()

    val valid = if (choice.length == 1 && choice[0] in 'a'..'d') {
        true
    } else {
        false
    }

    if (valid) {
        println("Order accepted")
    } else {
        println("Invalid choice!")
    }
}
