// COMP2850 Portfolio: Week 2

// Functions for working with triangle geometry

import kotlin.math.sqrt

typealias Triangle = Triple<Double, Double, Double>

fun isValidTriangle(triangle: Triangle): Boolean {
    val a = triangle.first
    val b = triangle.second
    val c = triangle.third

    return a > 0.0 && b > 0.0 && c > 0.0 &&
           a < b + c &&
           b < a + c &&
           c < a + b
}

fun triangleArea(triangle: Triangle): Double {
    require(isValidTriangle(triangle)) { "Invalid triangle" }
    val a = triangle.first
    val b = triangle.second
    val c = triangle.third

    val halfPerimeter = (a + b + c) / 2.0

    return sqrt(
        halfPerimeter *
        (halfPerimeter - a) *
        (halfPerimeter - b) *
        (halfPerimeter - c)
    )
}
