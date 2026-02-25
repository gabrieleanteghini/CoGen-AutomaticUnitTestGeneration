package com.hisen.entity;

// import necessary packages
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class isSingleValueTest {

    private AppointmentExample appointmentExample;

    // setup method to initialize the object before each test case
    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    // test case for isSingleValue() method - return true
    @Test
    public void testIsSingleValueTrue() {
        assertTrue(appointmentExample.isSingleValue());
    }

    // test case for isSingleValue() method - return false
    @Test
    public void testIsSingleValueFalse() {
        assertFalse(appointmentExample.isSingleValue());
    }
}
