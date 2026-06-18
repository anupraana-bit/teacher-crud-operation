import model.Animal;
import printer.ConsolePrinter;
import printer.ShoutPrinter;
import show.AnimalShow;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Animal> animals = List.of(
                new Animal("Cat", "meow"),
                new Animal("Dog", "woof"),
                new Animal("Cow", "moo")
        );

        System.out.println("-- Normal Show --");
        new AnimalShow(new ConsolePrinter()).run(animals);

        System.out.println("\n-- Shout Show --");
        new AnimalShow(new ShoutPrinter()).run(animals);
    }
}