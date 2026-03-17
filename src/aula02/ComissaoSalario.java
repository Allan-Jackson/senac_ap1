package aula02;

import java.util.Scanner;

/* EXERCÍCIO 4: CÁLCULO DE SALÁRIO COM COMISSÃO
 * DESCRIÇÃO: "enunciados/exercicio4"
 */
public class ComissaoSalario {
    public static void main(String[] args) {
        final double SALARY = 2000;
        final double comission = 0.15;
        var input = new Scanner(System.in);

        System.out.print("Insira o total de vendas realizadas: ");

        //get total sales
        int sales = input.nextInt();

        //apply comission
        double total = SALARY + (sales * comission);

        //show it to the user
        System.out.println("O ganho do mês foi de R$ " + total);
    }
}
