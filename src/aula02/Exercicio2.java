package aula02;

import java.util.Scanner;

/* EXERCÍCIO 2: MÉDIA SIMPLES DE 3
 * DESCRIÇÃO: "enunciados/exercicio2"
 */
public class Exercicio2 {
    public static void main(String[] args) {
        var entrada = new Scanner(System.in);

        System.out.print("Insira a primeira nota: ");
        double nota1 = entrada.nextDouble();

        System.out.print("Insira a segunda nota: ");
        double nota2 = entrada.nextDouble();

        System.out.print("Insira a terceira nota: ");
        double nota3 = entrada.nextDouble();

        double media = (nota1 + nota2 + nota3)/3;

        System.out.printf("A média da turma foi %.2f", media);
    }
}
