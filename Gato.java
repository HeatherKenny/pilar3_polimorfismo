public class Gato extends Animal {
    public Gato(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public void comer() {
        System.out.println(nome + " está comendo peixe.");
    }
}
