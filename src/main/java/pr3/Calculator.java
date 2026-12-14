package pr3;

public class Calculator {
    private void validate(double... values) throws InvalidInputException {
        for (double value : values) {
            if (!Double.isFinite(value)) {
                throw new InvalidInputException("Число повинно бути скінченним: " + value);
            }
        }
    }

    public double add(double a, double b) throws InvalidInputException {
        validate(a, b);
        return a + b;
    }

    public double subtract(double a, double b) throws InvalidInputException {
        validate(a, b);
        return a - b;
    }

    public double multiply(double a, double b) throws InvalidInputException {
        validate(a, b);
        return a * b;
    }

    public double divide(double a, double b) throws InvalidInputException {
        validate(a, b);
        if (b == 0) {
            throw new ArithmeticException("Ділення на нуль неможливе!");
        }
        return a / b;
    }

    public double sqrt(double value) throws InvalidInputException {
        validate(value);
        if (value < 0) {
            throw new InvalidInputException("Квадратний корінь з від'ємного числа не існує!");
        }
        return Math.sqrt(value);
    }
}
