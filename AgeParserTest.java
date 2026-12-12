// IDOMA REINHARD
//CIS/SWE/24/008

package edu.sen202.ex9;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Optional;

import org.junit.jupiter.api.Test;

class AgeParserTest {
    @Test
    void parsesBoundaryValuesAndLeadingZeroes() {
        assertAll(
                () -> assertEquals(Optional.of(0), AgeParser.parseAge("0")),
                () -> assertEquals(Optional.of(130), AgeParser.parseAge("130")),
                () -> assertEquals(Optional.of(7), AgeParser.parseAge("007")));
    }

    @Test
    void rejectsNullMalformedAndOutOfRangeInput() {
        assertAll(
                () -> assertEquals(Optional.empty(), AgeParser.parseAge(null)),
                () -> assertEquals(Optional.empty(), AgeParser.parseAge("")),
                () -> assertEquals(Optional.empty(), AgeParser.parseAge("abc")),
                () -> assertEquals(Optional.empty(), AgeParser.parseAge("-1")),
                () -> assertEquals(Optional.empty(), AgeParser.parseAge("+1")),
                () -> assertEquals(Optional.empty(), AgeParser.parseAge(" 42")),
                () -> assertEquals(Optional.empty(), AgeParser.parseAge("131")),
                () -> assertEquals(Optional.empty(),
                        AgeParser.parseAge("999999999999999999999")));
    }
}
