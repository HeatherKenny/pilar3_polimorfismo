import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Mesma variável do tipo Animal, comportamentos diferentes!
        Animal animal1 = new Cachorro("Rex", 3, "Labrador");
        Animal animal2 = new Gato("Mimi", 2);

        animal1.comer(); // "Rex está comendo ração."
        animal2.comer(); // "Mimi está comendo peixe."

        // Poder real: processar uma lista de tipos diferentes uniformemente
        List<Animal> animais = List.of(animal1, animal2);
        for (Animal a : animais) {
            a.comer(); // Cada um executa SEU próprio comer()
        }
    }
}
