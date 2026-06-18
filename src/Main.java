import com.student.repository.InMemoryStudentRepository;
import com.student.repository.StudentRepository;
import com.student.service.StudentService;
import com.student.ui.ConsoleUI;

/**
 * Main — Application Entry Point
 *
 * SRP : Responsible only for wiring up the application and starting it.
 * DIP : Constructs the concrete InMemoryStudentRepository, assigns it to the
 *       StudentRepository abstraction, then injects it into StudentService.
 *       Neither ConsoleUI nor StudentService ever knows which concrete repository is in use.
 */
public class Main {
    public static void main(String[] args) {

        // DIP — Dependency Inversion:
        // The concrete type is created once here (composition root).
        // High-level modules receive abstractions, not concretions.
        StudentRepository repository = new InMemoryStudentRepository();
        StudentService    service    = new StudentService(repository);
        ConsoleUI         ui         = new ConsoleUI(service);

        ui.start();
    }
}
