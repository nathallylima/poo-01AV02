import java.util.ArrayList;
import java.util.List;

abstract class Funcionario {
    protected String nome;
    protected double salarioBase;

    public Funcionario(String nome, double salarioBase) {
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    public abstract double calcularSalario();

    public void exibirDados() {
        System.out.printf("Nome: %s, Salário Final: R$%.2f\n", nome, calcularSalario());
    }
}

class Gerente extends Funcionario {
    public Gerente(String nome, double salarioBase) {
        super(nome, salarioBase);
    }

    @Override
    public double calcularSalario() {
        return salarioBase * 1.20;
    }
}

class Vendedor extends Funcionario {
    public Vendedor(String nome, double salarioBase) {
        super(nome, salarioBase);
    }

    @Override
    public double calcularSalario() {
        return salarioBase * 1.10;
    }
}

public class TesteFuncionario {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Gerente("Carlos", 5000.0));
        funcionarios.add(new Vendedor("Ana", 2500.0));

        System.out.println("Exibindo salários dos funcionários:");
        for (Funcionario f : funcionarios) {
            f.exibirDados();
        }
    }
}
