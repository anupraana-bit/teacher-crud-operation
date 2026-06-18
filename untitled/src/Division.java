public class Division implements Calculator {
    @Override
    public void calculation(double a, double b) {
        double result = a / b;
        System.out.println("Division: " + result);
    }
}
