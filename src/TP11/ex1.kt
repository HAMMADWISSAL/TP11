package TP11

fun calculate(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
    return operation(a, b)
//   type  d'operation adeclara mn be3d
}

fun main() {
    val addition = calculate(6, 2) { x, y -> x + y }
    println("Addition: $addition")

    val soustraction = calculate(9, 1) { x, y -> x - y }
    println("Soustraction: $soustraction")


    val multiplication = calculate(2, 4) { x, y -> x * y }
    println("Multiplication: $multiplication")
}
