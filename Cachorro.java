// Classe filho: herda tudo de Animal e adiciona/modifica o que precisa
public class Cachorro extends Animal {
    private String raca;

    public Cachorro(String nome, int idade, String raca) {
        super(nome, idade); // Chama o construtor do pai primeiro
        this.raca = raca;
    }

    public void latir() {
        System.out.println(nome + " está latindo! Au au!");
    }

    @Override // Sobrescreve o comportamento do pai com o seu próprio
    public void comer() {
        System.out.println(nome + " está comendo ração.");
    }
}
