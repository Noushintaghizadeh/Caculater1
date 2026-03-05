public class CalculatorService {

    public double calculate(double a, double b, char operator)
            throws InvalidOperationException {

        switch (operator) {
            case '+':
                return a + b;

            case '-':
                return a - b;

            case '*':
                return a * b;

            case '/':
                if (b == 0) {
                    throw new InvalidOperationException("Division by zero is not allowed!");
                }
                return a / b;

            default:
                throw new InvalidOperationException("Invalid operator: " + operator);
        }
    }}