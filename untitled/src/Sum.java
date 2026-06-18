public class Sum implements Calculator {
    @Override
    public void calculation(double a, double b) {
        double sum = a + b;
        System.out.println("Sum: " + sum);
    }
}