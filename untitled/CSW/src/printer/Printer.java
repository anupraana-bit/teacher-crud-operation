package printer;

import model.Animal;

// S — Single Responsibility: only defines printing behavior
// I — Interface Segregation: small, focused — one method only
public interface Printer {
    void print(Animal animal);
}
