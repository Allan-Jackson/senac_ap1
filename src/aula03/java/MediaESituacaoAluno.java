package aula03.java;

import java.util.Scanner;

//TODO: copiar o enunciado e colocar o 'link' -> 3º EXERCÍCIO
public class MediaESituacaoAluno {
    public static void main(String[] args) {
        var input = new Scanner(System.in);

        System.out.print("Insira a nota 1: ");
        double nota1 = input.nextDouble();
        System.out.print("Insira a nota 2: ");
        double nota2 = input.nextDouble();

        double media = (nota1 + nota2)/2;

        if(media >= 7)
            System.out.print("Aprovado");
        else if (media >= 5)
            System.out.print("Recuperação");
        else
            System.out.print("Reprovado");
    }
}
