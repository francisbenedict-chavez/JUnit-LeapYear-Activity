package com.apps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LeapYearTest {

    @Test
    @DisplayName("Test isLeapYear() - year divisible by 400")
    void testIsLeapYear_DivisibleBy400_ReturnsTrue() {
        // Assign
        int year = 2000;
        LeapYear leapYear = new LeapYear(year);
        boolean expectedResult = true;

        // Act
        boolean actualResult = leapYear.isLeapYear();

        // Assert
        assertEquals(expectedResult, actualResult);
    }

    @Test
    @DisplayName("Test isLeapYear() - year divisible by 100 but not by 400")
    void testIsLeapYear_DivisibleBy100ButNot400_ReturnsFalse() {
        // Assign
        int year = 1900;
        LeapYear leapYear = new LeapYear(year);
        boolean expectedResult = false;

        // Act
        boolean actualResult = leapYear.isLeapYear();

        // Assert
        assertEquals(expectedResult, actualResult);
    }

    @Test
    @DisplayName("Test isLeapYear() - year divisible by 4 but not by 100")
    void testIsLeapYear_DivisibleBy4ButNot100_ReturnsTrue() {
        // Assign
        int year = 2016;
        LeapYear leapYear = new LeapYear(year);
        boolean expectedResult = true;

        // Act
        boolean actualResult = leapYear.isLeapYear();

        // Assert
        assertEquals(expectedResult, actualResult);
    }

    @Test
    @DisplayName("Test isLeapYear() - year not divisible by 4")
    void testIsLeapYear_NotDivisibleBy4_ReturnsFalse() {
        // Assign
        int year = 2026;
        LeapYear leapYear = new LeapYear(year);
        boolean expectedResult = false;

        // Act
        boolean actualResult = leapYear.isLeapYear();

        // Assert
        assertEquals(expectedResult, actualResult);
    }

    @Test
    @DisplayName("Test isLeapYear() - negative year throws IllegalArgumentException")
    void testIsLeapYear_NegativeYear_ThrowsIllegalArgumentException() {
        // Assign
        int year = -100;
        LeapYear leapYear = new LeapYear(year);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> leapYear.isLeapYear());
    }
}
