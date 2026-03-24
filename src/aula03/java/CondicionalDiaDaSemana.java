package aula03.java;

import java.util.Scanner;

//TODO: copiar o enunciado e colocar o 'link' -> 1º EXERCÍCIO
public class CondicionalDiaDaSemana {

    public static void main(String[] args) {
        var input = new Scanner(System.in);
        System.out.println("Selecione um dia da semana conforme a relação abaixo:");
        System.out.println("1 -> Domingo");
        System.out.println("2 -> Segunda-Feira");
        System.out.println("3 -> Terça-Feira");
        System.out.println("4 -> Quarta-Feira");
        System.out.println("5 -> Quinta-Feira");
        System.out.println("6 -> Sexta-Feira");
        System.out.println("7 -> Sábado");
        System.out.print("\nDigite a opção desejada: ");

        int choseDay = input.nextInt();

        if(choseDay == 1 || choseDay == 7)
            System.out.println("Fim de semana");
        else if(choseDay > 1 && choseDay < 7)
            System.out.println("Dia comercial");
        else
            System.out.println("Dia inválido");
    }
}