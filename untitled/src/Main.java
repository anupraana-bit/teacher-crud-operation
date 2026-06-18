import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Calculator calc = CalculatorFactory.getCalculator("division");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        double a = sc.nextDouble();
        System.out.println("Enter the second number: ");
        double b = sc.nextDouble();
        calc.calculation(a, b);
    }
}
