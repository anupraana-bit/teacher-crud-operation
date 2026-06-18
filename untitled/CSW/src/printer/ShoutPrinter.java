package printer;

import model.Animal;

// O — Open/Closed: extended behavior without touching printer.ConsolePrinter
// L — Liskov Substitution: can replace printer.ConsolePrinter anywhere without breaking anything
public class ShoutPrinter implements Printer {
    @Override
    public void print(Animal a) {
        System.out.println((a.getName() + " says: " + a.getSound()).toUpperCase() + "!!!");
    }
}
