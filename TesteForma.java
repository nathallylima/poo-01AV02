abstract class Forma {
    protected String nome;
    public abstract double calcularArea();
    public void exibirNome() {
        System.out.println("Nome da forma: " + this.nome);
    }
}

class Circulo extends Forma {
    private double raio;

    public Circulo(String nome, double raio) {
        this.nome = nome;
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }
}

public class TesteForma {
    public static void main(String[] args) {
        Circulo meuCirculo = new Circulo("Círculo", 5.0);
        meuCirculo.exibirNome();
        System.out.printf("Área: %.2f\n", meuCirculo.calcularArea());
    }
}
