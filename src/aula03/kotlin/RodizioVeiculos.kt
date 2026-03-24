package aula03.kotlin

//TODO: copiar o enunciado e colocar o 'link' -> 4º EXERCÍCIO
fun main(){
    print("Insira o último dia da placa do seu veículo: ")
    val digitoPlaca = readln().toInt()

    print("Insira o dia útil da semana (de 1 a 5 para segunda à sexta): ")
    val diaSemana = readln().toInt()

    //validação
    val impedidoSegunda = (diaSemana == 1 && (digitoPlaca == 1 || digitoPlaca == 2))
    val impedidoTerca = (diaSemana == 2 && (digitoPlaca == 3 || digitoPlaca == 4))
    val impedidoQuarta = (diaSemana == 3 && (digitoPlaca == 5 || digitoPlaca == 6))
    val impedidoQuinta = (diaSemana == 4 && (digitoPlaca == 7 || digitoPlaca == 8))
    val impedidoSexta = (diaSemana == 5 && (digitoPlaca == 9 || digitoPlaca == 0))

    if (digitoPlaca < 0 || digitoPlaca > 9 || diaSemana < 1 || diaSemana > 5)
        print("Dia ou placa inválidos")
    if( impedidoSegunda
        || impedidoTerca
        || impedidoQuarta
        || impedidoQuinta
        || impedidoSexta) {
        print("Impedido de circular")
    }
    else {
        print("Circulação livre!")
    }
}