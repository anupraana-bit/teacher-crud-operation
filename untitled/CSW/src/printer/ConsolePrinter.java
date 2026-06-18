package printer;

import model.Animal;

// O — Open/Closed: new printer styles can be added without modifying this class
public class ConsolePrinter implements Printer {
    @Override
    public void print(Animal a) {
        System.out.println(a.getName() + " says: " + a.getSound());
    }
}
