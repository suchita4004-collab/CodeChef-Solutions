class DivisionByZeroExample {
    public static int divide(int numerator, int denominator) {
        if (denominator == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        return numerator / denominator;
    }
}

class Codechef {
    public static void main(String[] args) {
        int numerator = 10;
        int denominator = 0;

        try {
            int result = DivisionByZeroExample.divide(numerator, denominator);
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }
    }
}
