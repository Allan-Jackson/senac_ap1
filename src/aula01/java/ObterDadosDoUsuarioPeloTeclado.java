package aula01.java;

import java.util.Scanner;

public class ObterDadosDoUsuarioPeloTeclado {
    public static void main(String[] args) {
        //declaração das variáveis com tipos de classes
        Double nota1, nota2, nota3;
        Double media;

        //declaração e atribuição de constantes (variáveis finais) do mesmo tipo em uma mesma linha
        final Integer peso1 = 4, peso2 = 5, peso3 = 1;

        //OBTER ENTRADA DE DADOS DO USUÁRIO PELO TECLADO
        Scanner entrada = new Scanner(System.in); //objeto scanner é usada para obter do teclado

        System.out.print("Insira a primeira nota: "); //imprime o texto sem saltar linha
        nota1 = entrada.nextDouble();  //recebe a entrada do usuário como um 'Double'

        System.out.print("\nInsira a segunda nota: ");
        nota2 = entrada.nextDouble();

        System.out.print("\nInsira a terceira nota: ");
        nota3 = entrada.nextDouble();

        //processamento para obter a média ponderada das notas
        media = ( (nota1 * peso1) + (nota2 * peso2) + (nota3 * peso3) )/ (peso1 + peso2 + peso3);

        //exibição da média para o usuário
        System.out.println("A média ponderada das notas é igual à " + media);

    }
}
