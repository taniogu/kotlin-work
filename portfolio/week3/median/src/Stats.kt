// COMP2850 Portfolio: Week 3
// Function to calculate the median

fun median(values: List<Float>): Float {
    require(values.isNotEmpty()) { "Cannot calculate median of an empty list" }

    val sortedValues = values.sorted()
    val middle = sortedValues.size / 2

    return if (sortedValues.size % 2 == 0) {
        (sortedValues[middle - 1] + sortedValues[middle]) / 2.0f
    } else {
        sortedValues[middle]
    }
}
