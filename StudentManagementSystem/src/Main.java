import view.StudentView;

/**
 * Application entry point. Simply hands control over to the View layer,
 * which drives the menu loop.
 */
public class Main {
    public static void main(String[] args) {
        StudentView view = new StudentView();
        view.start();
    }
}
