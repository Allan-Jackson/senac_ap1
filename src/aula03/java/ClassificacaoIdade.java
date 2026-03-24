package aula03.java;

import java.util.Scanner;

//TODO: copiar o enunciado e colocar o 'link' -> 2º EXERCÍCIO
public class ClassificacaoIdade {
    public static void main(String[] args) {
        var input = new Scanner(System.in);

        System.out.print("Informe a idade do ser-humaninho: ");
        int idade = input.nextInt();

        if(idade < 0){
            System.out.print("Idade inválida");
        }else {
            if(idade < 13) {
                System.out.print("Criança");
            }else if(idade < 18) {
                System.out.print("Adolescente");
            }else if(idade < 60) {
                System.out.print("Adulto");
            }else {
                System.out.print("Idoso");
            }
        }
    }
}

