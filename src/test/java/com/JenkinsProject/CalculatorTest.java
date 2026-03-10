package com.JenkinsProject;

import junit.framework.TestCase;

public class CalculatorTest extends TestCase {

    // -------- ADD --------
    public void testAddInt() {
        assertEquals(10, Calculator.add(4, 6));
    }

    public void testAddDouble() {
        assertEquals(10.5, Calculator.add(5.2, 5.3));
    }

    // -------- SUBTRACT --------
    public void testSubtractInt() {
        assertEquals(2, Calculator.subtract(5, 3));
    }

    public void testSubtractDouble() {
        assertEquals(2.5, Calculator.subtract(5.5, 3.0));
    }

    // -------- MULTIPLY --------
    public void testMultiplyInt() {
        assertEquals(20, Calculator.multiply(4, 5));
    }

    public void testMultiplyDouble() {
        assertEquals(15.0, Calculator.multiply(3.0, 5.0));
    }

    // -------- DIVIDE --------
    public void testDivideInt() {
        assertEquals(2, Calculator.divide(10, 5));
    }

    public void testDivideDouble() {
        assertEquals(2.5, Calculator.divide(5.0, 2.0));
    }
}