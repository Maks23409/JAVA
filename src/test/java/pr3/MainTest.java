package pr3;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    private String execute(String input) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (Scanner scanner = new Scanner(input);
             PrintStream out = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            Main.run(scanner, out);
        }
        return buffer.toString(StandardCharsets.UTF_8);
    }

    @Test
    void validInput() {
        String output = execute("+ 5 3");
        assertTrue(output.contains("Результат: 8.0"));
        assertTrue(output.contains("Завершення обробки запиту користувача."));
    }

    @Test
    void textInsteadOfNumber() {
        String output = execute("+ abc 5");
        assertTrue(output.contains("Помилка вводу:"));
        assertTrue(output.contains("Завершення обробки запиту користувача."));
    }

    @Test
    void zeroDivisionInput() {
        String output = execute("/ 10 0");
        assertTrue(output.contains("Арифметична помилка:"));
        assertTrue(output.contains("Завершення обробки запиту користувача."));
    }

    @Test
    void customExceptionInput() {
        String output = execute("sqrt -16");
        assertTrue(output.contains("Некоректні вхідні дані:"));
        assertTrue(output.contains("Завершення обробки запиту користувача."));
    }

    @Test
    void unknownOperation() {
        String output = execute("% 2 3");
        assertTrue(output.contains("Невідома операція:"));
        assertTrue(output.contains("Завершення обробки запиту користувача."));
    }

    @Test
    void missingInput() {
        String output = execute("+ 2");
        assertTrue(output.contains("недостатньо даних"));
        assertTrue(output.contains("Завершення обробки запиту користувача."));
    }
}
