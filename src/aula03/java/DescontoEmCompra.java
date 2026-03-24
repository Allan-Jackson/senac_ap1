package aula03.java;

import java.util.Scanner;

//TODO: copiar o enunciado e colocar o 'link' -> 5º EXERCÍCIO
public class DescontoEmCompra {
    public static void main(String[] args) {

        final double DESCONTO_DINHEIRO = 0.10;
        final double DESCONTO_CARTAO = 0.05;
        var input = new Scanner(System.in);

        System.out.print("Insira o valor da sua compra: ");
        double total = input.nextDouble();
        System.out.println("Forma de pagamento: ");
        System.out.println("1 -> Dinheiro");
        System.out.println("2 -> Cartão");
        System.out.print("Selecione: ");
        int formaPagamento = input.nextInt();

        double desconto = 0.0;

        if(total >= 100 && formaPagamento == 1) {
            desconto = DESCONTO_DINHEIRO;
        }else if (total >= 100 && formaPagamento == 2){
            desconto = DESCONTO_CARTAO;
        }

        if(desconto > 0) {
            System.out.println("Você ganhou " + desconto*100 + "% de desconto!");
        }

        System.out.print("O valor final da sua compra é R$ " + (total - (total*desconto)));

    }
}
