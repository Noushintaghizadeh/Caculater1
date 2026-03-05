import java.util.Scanner;

public class CalculatorApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        CalculatorService calculatorService = new CalculatorService();
        HistoryService historyService = new HistoryService();

        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1) Simple Operation (+ - * /)");
            System.out.println("2) Show History");
            System.out.println("3) Clear History");
            System.out.println("0) Exit");
            System.out.print("Choose: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Enter first number: ");
                        double a = Double.parseDouble(scanner.nextLine());

                        System.out.print("Enter operator (+ - * /): ");
                        char op = scanner.nextLine().charAt(0);

                        System.out.print("Enter second number: ");
                        double b = Double.parseDouble(scanner.nextLine());

                        double result = calculatorService.calculate(a, b, op);

                        System.out.println("Result = " + result);
                        historyService.add(a + " " + op + " " + b + " = " + result);

                    } catch (InvalidOperationException e) {
                        System.out.println("Error: " + e.getMessage());
                    } catch (Exception e) {
                        System.out.println("Invalid number format.");
                    }
                    break;

                case 2:
                    historyService.show();
                    break;

                case 3:
                    historyService.clear();
                    break;

                case 0:
                    System.out.println("Bye 👋");
                    return;

                default:
                    System.out.println("Invalid menu option.");
            }
        }
    }
}