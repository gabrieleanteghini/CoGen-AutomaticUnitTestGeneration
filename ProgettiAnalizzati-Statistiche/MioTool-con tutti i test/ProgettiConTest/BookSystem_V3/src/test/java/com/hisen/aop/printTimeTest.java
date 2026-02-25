package com.hisen.aop;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class printTimeTest {

    private TimeHandler timeHandler;

    @Before
    public void setUp() {
        timeHandler = new TimeHandler();
    }

    @Test
    public void testPrintTime() {
        timeHandler.printTime();
        // Add assertions here if necessary
    }

    @Test
    public void testPrintTimeWithNullTime() {
        // Given
        timeHandler = new TimeHandler() {
            @Override
            public String getTime() {
                return null;
            }
        };

        // When
        assertThrows(NullPointerException.class, () -> timeHandler.printTime());
    }

    @Test
    public void testPrintTimeWithManyDigitsInYear() {
        // Given
        timeHandler = new TimeHandler() {
            @Override
            public String getTime() {
                return "1234567890-01-01 12:00:00";
            }
        };

        // When
        timeHandler.printTime();

        // Then
        // Add assertions here if necessary
    }
}
