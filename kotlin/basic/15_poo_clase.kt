class Nave{
    var nombre = ""
    var energia= 0
}

class Pistola (var tipo: String, var disparos: 0){
    fun disparar(){
        println("Disparando para ir a otro universo")
    }
}

fun main(){
    val navel= Nave()
    nave1.nombre="Nave de Rick"
    val nave2= Nave()
    nave2.nombre="Nave de Morty"
    nave2.energia=60
    println("${nave1.nombre}: ${nave1.energia}")
    println("${nave2.nombre}: ${nave2.energia}")
    val pistola1= Pistola("Unidireccional",5)
    val pistola2= Pistola("Bidireccional",15)
    pistola1.disparar()
    pistola2.disparar()
    println("${pistola1.tipo}")
    println("${pistola2.tipo}")
    pistola.ruizPuedeDespegar(4)
    pistola.ruiz
}