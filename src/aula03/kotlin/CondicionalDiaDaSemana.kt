package aula03.kotlin

//TODO: copiar o enunciado e colocar o 'link' -> 1º EXERCÍCIO
fun main(){
    println("Selecione um dia da semana conforme a relação abaixo:")
    println("1 -> Domingo")
    println("2 -> Segunda-Feira")
    println("3 -> Terça-Feira")
    println("4 -> Quarta-Feira")
    println("5 -> Quinta-Feira")
    println("6 -> Sexta-Feira")
    println("7 -> Sábado")
    print("\nDigite a opção desejada: ")

    val choseDay = readln().toInt()

    if(choseDay == 1 || choseDay == 7)
        println("Fim de semana")
    else if(choseDay > 1 && choseDay < 7)
        println("Dia comercial")
    else
        println("Dia inválido")

}