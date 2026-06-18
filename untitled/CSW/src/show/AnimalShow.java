package show;

import model.Animal;
import printer.Printer;
import java.util.List;

// D — Dependency Inversion: depends on Printer interface, not any concrete class
// L — Liskov Substitution: works correctly with ANY Printer implementation
public class AnimalShow {
    private final Printer printer;

    public AnimalShow(Printer printer) {
        this.printer = printer;
    }

    public void run(List<Animal> animals) {
        animals.forEach(printer::print);
    }
}
