import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Sample test class demonstrating basic unit testing with JUnit 5
 */
public class CalculatorTest {

    private Calculator calculator = new Calculator();

    @Test
    public void testAddition() {
        int result = calculator.add(5, 3);
        assertEquals(8, result, "5 + 3 should equal 8");
    }

    @Test
    public void testSubtraction() {
        int result = calculator.subtract(10, 4);
        assertEquals(6, result, "10 - 4 should equal 6");
    }

    @Test
    public void testMultiplication() {
        int result = calculator.multiply(6, 7);
        assertEquals(42, result, "6 * 7 should equal 42");
    }

    @Test
    public void testDivision() {
        int result = calculator.divide(20, 4);
        assertEquals(5, result, "20 / 4 should equal 5");
    }

    @Test
    public void testDivisionByZeroThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.divide(10, 0);
        }, "Division by zero should throw IllegalArgumentException");
    }

    @Test
    public void testAdditionWithNegativeNumbers() {
        int result = calculator.add(-5, -3);
        assertEquals(-8, result, "-5 + -3 should equal -8");
    }

    @Test
    public void testMultiplicationWithZero() {
        int result = calculator.multiply(100, 0);
        assertEquals(0, result, "Any number multiplied by 0 should equal 0");
    }
}
