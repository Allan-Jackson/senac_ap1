package aula03.java;

import java.util.Scanner;

//TODO: copiar o enunciado e colocar o 'link' -> 4º EXERCÍCIO
public class RodizioVeiculos {
    public static void main(String[] args) {
        var input = new Scanner(System.in);

        System.out.print("Insira o último dia da placa do seu veículo: ");
        int digitoPlaca =input.nextInt();

        System.out.print("Insira o dia útil da semana (de 1 a 5 para segunda à sexta): ");
        int diaSemana =input.nextInt();

        //validação
        boolean impedidoSegunda = (diaSemana == 1 && (digitoPlaca == 1 || digitoPlaca == 2));
        boolean impedidoTerca = (diaSemana == 2 && (digitoPlaca == 3 || digitoPlaca == 4));
        boolean impedidoQuarta = (diaSemana == 3 && (digitoPlaca == 5 || digitoPlaca == 6));
        boolean impedidoQuinta = (diaSemana == 4 && (digitoPlaca == 7 || digitoPlaca == 8));
        boolean impedidoSexta = (diaSemana == 5 && (digitoPlaca == 9 || digitoPlaca == 0));

        if (digitoPlaca < 0 || digitoPlaca > 9 || diaSemana < 1 || diaSemana > 5)
            System.out.print("Dia ou placa inválidos");
        if( impedidoSegunda
                || impedidoTerca
                || impedidoQuarta
                || impedidoQuinta
                || impedidoSexta) {
            System.out.print("Impedido de circular");
        }
        else {
            System.out.print("Circulação livre!");
        }

    }
}
