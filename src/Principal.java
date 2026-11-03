import java.util.Collections;
import java.util.Scanner;

public class Principal {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o limite do seu cartão: ");
        double limite = scanner.nextDouble();
        Cartao cartao = new Cartao(limite);

        int sair = 1;
        while (sair != 0) {
            System.out.println("Qual a descrição da sua compra?");
            String descricao = scanner.next();
            System.out.println("Digite qual o valor da sua compra");
            double valor = scanner.nextDouble();

            Compra compra = new Compra(valor, descricao);
            boolean aprovada = cartao.verificarCompra(compra);
            if(aprovada){
                System.out.println("A compra foi realizada com sucesso!");
                System.out.println("Digite 0 para sair ou 1 para continuar");
                sair = scanner.nextInt();
            } else {
                System.out.println("Saldo insuficiente!");
                sair = 0;
            }
        }
        System.out.println("||||||||||||||||||||||||||||");
        System.out.println("compras realizadas:");
        Collections.sort(cartao.getListaCompras());
        for (Compra credito : cartao.getListaCompras()) {
            System.out.println(credito.getDescricao() + " -- " + credito.getValor());

        }
        System.out.println("||||||||||||||||||||||||||||");
        System.out.println("Saldo do cartão: " + cartao.getSaldo());
    }
}
