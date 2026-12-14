package pr3;

import java.io.PrintStream;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            run(scanner, System.out);
        }
    }

    public static void run(Scanner scanner, PrintStream out) {
        Calculator calculator = new Calculator();
        scanner.useLocale(Locale.US);
        try {
            out.print("Оберіть операцію (+, -, *, /, sqrt): ");
            String operation = scanner.next();
            double result;

            if (operation.equalsIgnoreCase("sqrt")) {
                out.print("Введіть число: ");
                result = calculator.sqrt(scanner.nextDouble());
            } else {
                out.print("Введіть перше число: ");
                double a = scanner.nextDouble();
                out.print("Введіть друге число: ");
                double b = scanner.nextDouble();

                switch (operation) {
                    case "+": result = calculator.add(a, b); break;
                    case "-": result = calculator.subtract(a, b); break;
                    case "*": result = calculator.multiply(a, b); break;
                    case "/": result = calculator.divide(a, b); break;
                    default: throw new InvalidInputException("Невідома операція: " + operation);
                }
            }
            out.println("Результат: " + result);
        } catch (InputMismatchException e) {
            out.println("Помилка вводу: введено текст або некоректне число!");
        } catch (ArithmeticException e) {
            out.println("Арифметична помилка: " + e.getMessage());
        } catch (InvalidInputException e) {
            out.println("Некоректні вхідні дані: " + e.getMessage());
        } catch (NoSuchElementException e) {
            out.println("Помилка вводу: недостатньо даних!");
        } finally {
            out.println("Завершення обробки запиту користувача.");
        }
    }
}
