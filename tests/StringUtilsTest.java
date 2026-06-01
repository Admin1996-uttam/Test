import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Sample test class demonstrating string utility testing
 */
@DisplayName("StringUtils Test Suite")
public class StringUtilsTest {

    private StringUtils stringUtils;

    @BeforeEach
    public void setUp() {
        stringUtils = new StringUtils();
    }

    @Test
    @DisplayName("Should reverse a string correctly")
    public void testReverseString() {
        String result = stringUtils.reverse("Hello");
        assertEquals("olleH", result);
    }

    @Test
    @DisplayName("Should return empty string when input is empty")
    public void testReverseEmptyString() {
        String result = stringUtils.reverse("");
        assertEquals("", result);
    }

    @Test
    @DisplayName("Should check if string is palindrome")
    public void testIsPalindrome() {
        assertTrue(stringUtils.isPalindrome("racecar"));
        assertTrue(stringUtils.isPalindrome("a"));
        assertFalse(stringUtils.isPalindrome("hello"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"hello", "HELLO", "HeLLo"})
    @DisplayName("Should convert string to uppercase")
    public void testToUpperCase(String input) {
        String result = stringUtils.toUpperCase(input);
        assertEquals(input.toUpperCase(), result);
    }

    @Test
    @DisplayName("Should handle null strings gracefully")
    public void testNullHandling() {
        assertThrows(NullPointerException.class, () -> {
            stringUtils.reverse(null);
        });
    }

    @Test
    @DisplayName("Should count vowels in a string")
    public void testCountVowels() {
        assertEquals(2, stringUtils.countVowels("hello"));
        assertEquals(0, stringUtils.countVowels("xyz"));
        assertEquals(5, stringUtils.countVowels("aeiou"));
    }
}
