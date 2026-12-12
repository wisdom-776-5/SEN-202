// IDOMA REINHARD
//CIS/SWE/24/008

package edu.sen202.ex9;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BoundaryExamplesTest {
    @Test
    void checksLeapYearsAndTheirBoundaries() {
        assertTrue(BoundaryExamples.isLeapYear(2024));
        assertFalse(BoundaryExamples.isLeapYear(2023));
        assertFalse(BoundaryExamples.isLeapYear(1900));
        assertTrue(BoundaryExamples.isLeapYear(2000));
    }

    @Test
    void rejectsNonpositiveYears() {
        assertThrows(IllegalArgumentException.class, () -> BoundaryExamples.isLeapYear(0));
        assertThrows(IllegalArgumentException.class, () -> BoundaryExamples.isLeapYear(-1));
    }

    @Test
    void returnsMonthLengths() {
        assertEquals(31, BoundaryExamples.daysInMonth(1, false));
        assertEquals(30, BoundaryExamples.daysInMonth(4, false));
        assertEquals(28, BoundaryExamples.daysInMonth(2, false));
        assertEquals(29, BoundaryExamples.daysInMonth(2, true));
    }

    @Test
    void rejectsMonthsOutsideTheCalendarRange() {
        assertThrows(IllegalArgumentException.class,
                () -> BoundaryExamples.daysInMonth(0, false));
        assertThrows(IllegalArgumentException.class,
                () -> BoundaryExamples.daysInMonth(13, false));
    }

    @Test
    void searchesSortedArrays() {
        int[] values = {2, 4, 6, 8, 10};
        assertEquals(2, BoundaryExamples.binarySearch(values, 6));
        assertEquals(-1, BoundaryExamples.binarySearch(values, 7));
    }

    @Test
    void handlesEmptyAndSingleElementArrays() {
        assertEquals(-1, BoundaryExamples.binarySearch(new int[0], 7));
        assertEquals(0, BoundaryExamples.binarySearch(new int[] {4}, 4));
        assertEquals(-1, BoundaryExamples.binarySearch(new int[] {4}, 7));
    }

    @Test
    void rejectsNullSearchArray() {
        assertThrows(NullPointerException.class,
                () -> BoundaryExamples.binarySearch(null, 7));
    }
}
