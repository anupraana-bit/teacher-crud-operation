public class Product implements Calculator {
    @Override
    public void calculation(double a, double b) {
        double result = a * b;
        System.out.println("Result: " + result);
    }
}