package pr3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void addition() throws InvalidInputException {
        assertEquals(8.0, calculator.add(5, 3), 0.000001);
        assertEquals(-2.0, calculator.add(-5, 3), 0.000001);
    }

    @Test
    void subtraction() throws InvalidInputException {
        assertEquals(6.0, calculator.subtract(10, 4), 0.000001);
    }

    @Test
    void multiplication() throws InvalidInputException {
        assertEquals(10.0, calculator.multiply(4, 2.5), 0.000001);
    }

    @Test
    void division() throws InvalidInputException {
        assertEquals(5.0, calculator.divide(15, 3), 0.000001);
    }

    @Test
    void divisionByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(10, 0));
        assertThrows(ArithmeticException.class, () -> calculator.divide(10, -0.0));
    }

    @Test
    void squareRoot() throws InvalidInputException {
        assertEquals(5.0, calculator.sqrt(25), 0.000001);
    }

    @Test
    void negativeSquareRoot() {
        assertThrows(InvalidInputException.class, () -> calculator.sqrt(-16));
    }

    @Test
    void invalidNumbers() {
        assertThrows(InvalidInputException.class, () -> calculator.add(Double.NaN, 1));
        assertThrows(InvalidInputException.class, () -> calculator.subtract(1, Double.POSITIVE_INFINITY));
        assertThrows(InvalidInputException.class, () -> calculator.multiply(Double.NEGATIVE_INFINITY, 2));
        assertThrows(InvalidInputException.class, () -> calculator.divide(1, Double.NaN));
        assertThrows(InvalidInputException.class, () -> calculator.sqrt(Double.POSITIVE_INFINITY));
    }
}
