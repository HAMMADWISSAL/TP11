package TP11
fun main() {

    val paire: (Int) -> Boolean = { number -> number % 2 == 0 }


    val numbers = listOf(1, 2, 3, 4, 5)

    numbers.forEach { number ->
        if (paire(number)) {
            println("$number est pair.")
        } else {
            println("$number est impair.")
        }
    }
}
