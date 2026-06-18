public class CalculatorFactory {
    public static Calculator getCalculator(String type) {
        if (type.equalsIgnoreCase("sum")) {
            return new Sum();
        }
        if (type.equalsIgnoreCase("product")) {
            return new Product();
        }
        if (type.equalsIgnoreCase("division")) {
            return new Division();
        }
        return null;
    }
}