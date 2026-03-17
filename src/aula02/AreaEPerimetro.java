package aula02;

import java.util.Scanner;

/* EXERCÍCIO 5: CÁLCULO DE ÁREA E PERÍMETRO DE UM RETÂNGULO
 * DESCRIÇÃO: "enunciados/exercicio5"
 */
public class AreaEPerimetro {
    public static void main(String[] args) {
        var input = new Scanner(System.in);

        System.out.print("Insira o valor da base do retângulo: ");
        double base = input.nextDouble();
        System.out.print("Insira o valor da altura do retângulo: ");
        double height = input.nextDouble();

        double area = base * height;
        double perimeter = 2 * base + 2 * height;

        System.out.println("---------- Medidas do retângulo ----------");
        System.out.printf("Área: %.2f m²\n", area);
        System.out.printf("Perímetro: %.2f m", perimeter);
    }
}
