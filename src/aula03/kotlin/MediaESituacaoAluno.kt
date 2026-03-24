package aula03.kotlin

//TODO: copiar o enunciado e colocar o 'link' -> 3º EXERCÍCIO
fun main(){
    print("Insira a nota 1: ")
    val nota1 = readln().toDouble()
    print("Insira a nota 2: ")
    val nota2 = readln().toDouble()

    val media = (nota1 + nota2)/2

    if(media >= 7)
        print("Aprovado")
    else if (media >= 5)
        print("Recuperação")
    else
        print("Reprovado")
}