// IDOMA REINHARD
//CIS/SWE/24/008

package edu.sen202.ex9;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class StringCalculatorTest {
    @Test
    void emptyStringGivesZero() {
        assertEquals(0, StringCalculator.add(""));
    }

    @Test
    void sumsSingleAndCommaSeparatedNumbers() {
        assertEquals(1, StringCalculator.add("1"));
        assertEquals(3, StringCalculator.add("1,2"));
    }

    @Test
    void treatsNewlinesAsDelimiters() {
        assertEquals(6, StringCalculator.add("1\n2,3"));
    }

    @Test
    void acceptsCustomDelimiter() {
        assertEquals(3, StringCalculator.add("//;\n1;2"));
    }

    @Test
    void rejectsNegativeNumbersAndListsEveryNegative() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> StringCalculator.add("1,-2,3,-4"));
        assertEquals("negatives not allowed: -2, -4", exception.getMessage());
    }
}
