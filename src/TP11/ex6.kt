package TP11
class NumberFormatException(message : String): Exception(message)
fun convertToInt(text : String) : Int{

    return try {
        val valeur = text.toInt()
        if(valeur < 0 ){
            throw NumberFormatException("Les nombres négatives sont non autorisée : $valeur")
        }
        valeur
    }catch (e: ArithmeticException){
        println("le text $text n'est pas un nombre valide ${e.message}")
        0
    }
}
fun main(){
        println(convertToInt("259"))
        println(convertToInt("-99"))
        println(convertToInt("abc"))
    }
