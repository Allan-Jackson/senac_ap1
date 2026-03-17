package aula01.kotlin

//PONTO DE ENTRADA DO CÓDIGO: FUNÇÃO MAIN
fun main(args: Array<String>) { //pode ser escrita sem o args, apenas "fun main(){}"


    //DECLARAÇÃO DE VARIÁVEIS
    //keyword: 'var' -> MUTABLE VARIABLES

    //inteiro
    var var1: Int


    //real
    var var2: Float
    var var3: Double


    //textual
    var var4: Char
    var var5: String


    //boolean
    var var6: Boolean

    //inteiro por inferência
    var var7 = 8

    //double por inferência
    var var8 = 7.3

    //CONSTANTES
    //usamos 'val' para variáveis que não podem ser reatribuidas
    //essas constantes precisam ter o tipo definido na declaração isolada
    val constante: Int

    constante = 80

    println(constante)
}