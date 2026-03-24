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

    //keyword: 'val' -> IMMUTABLE VARIABLES
    //essas variáveis imutáveis precisam ter o tipo definido na declaração isolada
    val immutable: Int

    immutable = 80 //a atribuição pode ser feita depois, mas apenas uma vez

    val textoImutavel = "Banana"

    // textoImutavel = "Maça" -> ERRO!!!


    // DECLARAÇÃO DE MÚLTIPLAS VARIÁVEIS EM UMA MESMA LINHA DÁ ERRO
    // var nota1, nota2, nota3: Double;


    //CONSTANTES
    //keyword: 'const val' -> CONSTANTS

    /* IMMUTABLE VARIABLES VS CONSTANTS
     *
     * VALOR CONHECIDO:
     * Uma variável imutável tem o valor conhecido em RUNTIME (TEMPO DE EXECUÇÃO)
     * Uma constante tem o valor conhecido em COMPILE TIME (TEMPO DE COMPILAÇÃO)
     *
     * INICIALIZAÇÃO:
     * variável imutável pode ser inicializada de uma função, construtor ou requisição de rede
     * constante deve ser inicializada de valor primitivo ou String na declaração
     *
     * ESCOPO DE DECLARAÇÃO:
     * variável imutável pode ser declarada de qualquer lugar (top-level, dentro de classe, função ou objeto)
     * constante só pode ser declarada em top-level ou dentro de object ou companion object
     *
     * PERFORMANCE:
     * variável imutável envolve um campo privado e um metodo getter em runtime
     * constante tem o valor copiado diretamente no bytecode em qualquer lugar em que for usada, otimiando a performance
     *
     * QUANDO USAR:
     *
     * Use variável imutável quando o valor é atribuído uma única vez, mas pode ser dinâmico (só se sabe durante a execução);
     * Use constante quando o valor já é conhecido antes mesmo da execução do programa, como uma extensão de arquivo
     * ou uma constante matemática (ex: PI)
     */

    println(immutable)
}