package aula01.kotlin

fun main() {

    //declaração e atribuição de constantes (variáveis finais) do mesmo tipo em uma mesma linha
    val peso1 = 4
    val peso2 = 5
    val peso3 = 1

    //OBTER ENTRADA DE DADOS DO USUÁRIO PELO TECLADO

    print("Insira a primeira nota: "); //imprime o texto sem saltar linha
    val entrada = readln()  //lê a entrada e retorna como string
    val nota1: Double = entrada.toDouble();  //converte a entrada recebida para 'Double'

    print("Insira a segunda nota: ");
    val nota2: Double = readln().toDouble();

    print("Insira a terceira nota: ");
    val nota3: Double = readln().toDouble();

    //processamento para obter a média ponderada das notas
    val media: Double = ( (nota1 * peso1) + (nota2 * peso2) + (nota3 * peso3) )/ (peso1 + peso2 + peso3);

    //exibição da média para o usuário
    println("A média ponderada das notas é igual à $media");
}

