abstract class Animal {
    public abstract void emitirSom();
}

class Cachorro extends Animal {
    @Override
    public void emitirSom() {
        System.out.println("Au au!");
    }
}

class Gato extends Animal {
    @Override
    public void emitirSom() {
        System.out.println("Miau!");
    }
}

class Passaro extends Animal {
    @Override
    public void emitirSom() {
        System.out.println("Piu piu!");
    }
}

public class TesteAnimal {
    public static void main(String[] args) {
        Animal[] animais = {new Cachorro(), new Gato(), new Passaro()};

        System.out.println("Sons dos animais:");
        for (Animal animal : animais) {
            animal.emitirSom();
        }
    }
}
