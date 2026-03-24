package aula03.kotlin

//TODO: copiar o enunciado e colocar o 'link' -> 2º EXERCÍCIO
fun main(){
    print("Informe a idade do ser-humaninho: ")
    val idade = readln().toInt()

    if(idade < 0){
        print("Idade inválida")
    }else {
        if(idade < 13) {
            print("Criança")
        }else if(idade < 18) {
            print("Adolescente")
        }else if(idade < 60) {
            print("Adulto")
        }else {
            print("Idoso")
        }
    }
}
