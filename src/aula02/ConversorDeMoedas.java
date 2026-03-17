package aula02;

import java.util.Scanner;

/* EXERCÍCIO 3: CONVERSOR DE MOEDA
 * DESCRIÇÃO: "enunciados/exercicio3"
 */
public class ConversorDeMoedas {
    public static void main(String[] args) {
        var input = new Scanner(System.in);

        System.out.print("Valor em reais: R$ ");
        double valorEmReal = input.nextDouble();
        System.out.print("Insira a cotação do dólar: US$ ");
        double cotacao = input.nextDouble();

        double valorEmDolar = valorEmReal / cotacao;

        System.out.println("O valor em dólares é de US$ " + valorEmDolar);

    }
}
