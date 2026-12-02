package com.example.calc;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    @Test
    void basicOperations() {
        assertEquals(9.0, Calculator.add(6, 3));
        assertEquals(3.0, Calculator.subtract(6, 3));
        assertEquals(18.0, Calculator.multiply(6, 3));
        assertEquals(2.0, Calculator.divide(6, 3));
    }

    @Test
    void divisionByZeroThrows() {
        assertThrows(ArithmeticException.class, () -> Calculator.divide(1, 0));
    }
}
