package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StringCalculatorTest {
    private StringCalculator calculator;

    @BeforeEach
    void setup() {
        calculator = new StringCalculator();
    }

    @Test
    void shouldReturnZeroForEmptyString() {
        assertEquals(0, calculator.add("0"));
    }

    @Test
    void shouldReturnNumberWhenSingleValueGiven() {
        assertEquals(1, calculator.add("1"));
        assertEquals(5, calculator.add("5"));
    }

    @Test
    void shouldReturnSumOfTwoNumbers() {
        assertEquals(3, calculator.add("1,2"));
        assertEquals(10, calculator.add("4,6"));
    }

    @Test
    void testMultipleNumbers() {
        assertEquals(10, calculator.add("1,2,3,4"));
    }

    @Test
    void testNewLineAsDelimiter() {
        assertEquals(6, calculator.add("1\n2,3"));
    }

    @Test
    void testCustomDelimiter() {
        assertEquals(3, calculator.add("//;\n1;2"));
    }

    @Test
    void testNegativeNumberThrowsException() {
        try {
            calculator.add("1,-2,3,-4");
        } catch (IllegalArgumentException e) {
            assertEquals("negative input not allowed -2, -4", e.getMessage());
        }
    }

    @Test
    void testMultipleCustomDelimitersOrEdgeCases() {
        assertEquals(15, calculator.add("1,2\n3,4\n5"));
    }
}
