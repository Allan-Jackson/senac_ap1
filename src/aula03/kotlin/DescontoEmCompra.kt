package aula03.kotlin

//TODO: copiar o enunciado e colocar o 'link' -> 5º EXERCÍCIO

const val DESCONTO_DINHEIRO = 0.10
const val DESCONTO_CARTAO = 0.05

fun main() {
    print("Insira o valor da sua compra: ")
    val total = readln().toDouble()
    println("Forma de pagamento: ")
    println("1 -> Dinheiro")
    println("2 -> Cartão")
    print("Selecione: ")
    val formaPagamento = readln().toInt()

    var desconto: Double = 0.0

    if(total >= 100 && formaPagamento == 1) {
        desconto = DESCONTO_DINHEIRO
    }else if (total >= 100 && formaPagamento == 2){
        desconto = DESCONTO_CARTAO
    }

    if(desconto > 0) {
        println("Você ganhou ${desconto*100}% de desconto!")
    }

    print("O valor final da sua compra é R$ ${total - (total*desconto)}")
}