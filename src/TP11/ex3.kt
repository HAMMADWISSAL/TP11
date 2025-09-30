package TP11
fun main() {
    val nombres = listOf(10, 20, 30, 40, 50, 60)


    val somme = nombres.fold(0) { acc, num -> acc + num }

    println(somme)
}
