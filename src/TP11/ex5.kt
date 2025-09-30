package TP11
fun dévision(dividende: Int, diviseur: Int): Double? {
    return try {
        dividende.toDouble() / diviseur
    } catch (e: ArithmeticException) {
        println("Erreur : division par zéro ! ${e.message}")
        null
    }
}
fun main(){
        println(dévision(10, 2))
        println(dévision(10, 0))
    }

