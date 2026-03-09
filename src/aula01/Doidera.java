package aula01;

import java.util.Scanner;

public class Doidera {
    public static void main(String[] args) {
        Double nota1, nota2, nota3;
        Double media;
        Integer peso1 = 4, peso2 = 5, peso3 = 1;

        Scanner entrada = new Scanner(System.in);

        System.out.print("Insira a primeira nota: ");
        nota1 = entrada.nextDouble();

        System.out.print("\nInsira a segunda nota: ");
        nota2 = entrada.nextDouble();

        System.out.print("\nInsira a terceira nota: ");
        nota3 = entrada.nextDouble();

        media = ( (nota1 * peso1) + (nota2 * peso2) + (nota3 * peso3) )/ (peso1 + peso2 + peso3);

        System.out.println("A média ponderada das notas é igual à " + media);

    }
}
