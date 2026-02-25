package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andExpectReturnTimeEqualToTest {

    private AppointmentExample appointmentExample;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testAndExpectReturnTimeEqualTo() {
        Date value = new Date(); // Replace with your desired date

        Criteria result = appointmentExample.andExpectReturnTimeEqualTo(value);

        // Add your assertions here
        // For example:
        // assertNotNull(result);
        // assertEquals(value, result.getExpectReturnTime());
    }

}
