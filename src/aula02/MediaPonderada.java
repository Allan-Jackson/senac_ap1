package aula02;

import java.util.Scanner;

/* EXERCÍCIO 6: CÁLCULO DE MÉDIA PONDERADA
 * DESCRIÇÃO: "enunciados/exercicio6"
 */
public class MediaPonderada {
    public static void main(String[] args) {
        var input = new Scanner(System.in);
        final int PESO1 = 2;
        final int PESO2 = 3;
        final int PESO3 = 5;

        System.out.print("Insira a primeira nota do aluno: ");
        double nota1 = input.nextDouble();
        System.out.print("Insira a primeira nota do aluno: ");
        double nota2 = input.nextDouble();
        System.out.print("Insira a primeira nota do aluno: ");
        double nota3 = input.nextDouble();

        double media = (nota1 * PESO1 + nota2 * PESO2 + nota3 * PESO3) / (PESO1 + PESO2 + PESO3);

        System.out.println("A média ponderada do aluno é: " + media);
    }
}
