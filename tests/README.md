# Java Test Samples

This folder contains sample test code using JUnit 5 for Java testing.

## Test Files

### 1. **CalculatorTest.java**
Tests for basic arithmetic operations:
- Addition
- Subtraction
- Multiplication
- Division
- Exception handling for division by zero
- Negative number operations

### 2. **StringUtilsTest.java**
Tests for string utility operations:
- String reversal
- Palindrome checking
- Case conversion
- Parameterized tests
- Vowel counting
- Null handling

## Running the Tests

### Using Maven
```bash
mvn clean test
```

### Using Gradle
```bash
gradle test
```

### Using IDE
- Right-click on test file → Run Tests
- Or use keyboard shortcut (varies by IDE)

## Test Dependencies

- **JUnit 5 (Jupiter)** - Testing framework
- **Maven** - Build and dependency management

## Sample Test Structure

```java
@Test
@DisplayName("Test description")
public void testMethodName() {
    // Arrange
    int input = 5;
    
    // Act
    int result = calculator.add(input, 3);
    
    // Assert
    assertEquals(8, result);
}
```

## Assertions Used

- `assertEquals()` - Check if two values are equal
- `assertThrows()` - Check if exception is thrown
- `assertTrue()` / `assertFalse()` - Check boolean conditions

## Getting Started

1. Install Java 11+
2. Install Maven
3. Run tests with: `mvn clean test`
4. Check test reports in `target/surefire-reports/`

## References

- [JUnit 5 Documentation](https://junit.org/junit5/docs/current/user-guide/)
- [Maven Testing Guide](https://maven.apache.org/guides/introduction/introduction-to-the-build-lifecycle.html)
