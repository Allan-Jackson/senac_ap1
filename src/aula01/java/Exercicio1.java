package aula01.java;

import java.util.Scanner;

/* EXERCÍCIO 1: DIVISÃO DE CONTA EM UM BAR
 * DESCRIÇÃO: "enunciados/exercicio1"
 */
public class Exercicio1 {
    public static void main(String[] args) {
        double valorExtra1 = 0;
        double valorExtra2 = 0;
        double valorExtra3 = 0;
        double valorExtra4 = 0;

        double total = 0;
        double valorBase = 0;

        Scanner entrada = new Scanner(System.in);

        System.out.print("\nDigite o valor total da conta: ");
        total = entrada.nextDouble();

        System.out.print("\nDigite o valor extra da pessoa 1:");
        valorExtra1 = entrada.nextDouble();
        System.out.print("\nDigite o valor extra da pessoa 2:");
        valorExtra2 = entrada.nextDouble();
        System.out.print("\nDigite o valor extra da pessoa 3:");
        valorExtra3 = entrada.nextDouble();
        System.out.print("\nDigite o valor extra da pessoa 4:");
        valorExtra4 = entrada.nextDouble();

        valorBase = total / 4;

        System.out.println("\n--- Resultado ---\n");
        System.out.printf("Pessoa 1: R$ %.2f\n", (valorBase+valorExtra1));
        System.out.printf("Pessoa 2: R$ %.2f\n", (valorBase+valorExtra2));
        System.out.printf("Pessoa 3: R$ %.2f\n", (valorBase+valorExtra3));
        System.out.printf("Pessoa 4: R$ %.2f\n", (valorBase+valorExtra4));
    }
}
