package TP11
import kotlin.random.Random

fun main() {
    val numbers = List(20) { Random.nextInt(1, 21) }
    println("Liste des nombres aléatoires: $numbers")

//it renference de numbers
    val even = numbers.filter { it % 2 == 0 }
    println("Nombres pairs: $even")


    val odd = numbers.filter { it % 2 != 0 }
    println("Nombres impairs: $odd")


    val sup = numbers.filter { it > 10 }
    println("Nombres supérieurs à 10: $sup")
}
