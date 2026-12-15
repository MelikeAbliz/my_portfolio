
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void shouldAddTwoNumbers() {
        int result = calculator.add(10, 20);
        assertEquals(30, result);
    }

    @Test
    void shouldSubtractTwoNumbers() {
        int result = calculator.subtract(20, 10);
        assertEquals(10, result);
    }
}
