import java.util.Scanner;

abstract class Pagamento {
    protected double valor;

    public Pagamento(double valor) {
        this.valor = valor;
    }

    public abstract void processarPagamento();
}

class CartaoCredito extends Pagamento {
    public CartaoCredito(double valor) {
        super(valor);
    }

    @Override
    public void processarPagamento() {
        System.out.printf("Pagamento de R$%.2f realizado com cartão de crédito.\n", valor);
    }
}

class Boleto extends Pagamento {
    public Boleto(double valor) {
        super(valor);
    }

    @Override
    public void processarPagamento() {
        System.out.printf("Pagamento de R$%.2f realizado via boleto bancário.\n", valor);
    }
}

public class TestePagamento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor do pagamento: ");
        double valor = scanner.nextDouble();

        System.out.println("Escolha a forma de pagamento:");
        System.out.println("1 - Cartão de Crédito");
        System.out.println("2 - Boleto");
        int escolha = scanner.nextInt();

        Pagamento pagamento;

        if (escolha == 1) {
            pagamento = new CartaoCredito(valor);
        } else if (escolha == 2) {
            pagamento = new Boleto(valor);
        } else {
            System.out.println("Opção inválida.");
            scanner.close();
            return;
        }

        pagamento.processarPagamento();
        scanner.close();
    }
}
