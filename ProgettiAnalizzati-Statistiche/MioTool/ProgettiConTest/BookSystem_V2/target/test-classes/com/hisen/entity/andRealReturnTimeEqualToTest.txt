package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andRealReturnTimeEqualToTest {

    private AppointmentExample appointmentExample;

    @Before
    public void setup() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testAndRealReturnTimeEqualTo() {
        // Test with a null value
        AppointmentExample.Criteria result1 = appointmentExample.andRealReturnTimeEqualTo(null);
        assertNull(result1, "Criteria should be null when value is null");

        // Test with a non-null value
        Date value = new Date();
        AppointmentExample.Criteria result2 = appointmentExample.andRealReturnTimeEqualTo(value);
        assertNotNull(result2, "Criteria should not be null when value is non-null");
        assertEquals("real_return_time =", result2.getCriterion(), "Incorrect criterion");
        assertEquals(value, result2.getValue(), "Incorrect value");
        assertEquals("realReturnTime", result2.getProperty(), "Incorrect property");
        assertEquals(appointmentExample, result2, "Incorrect returned object");
    }

}
