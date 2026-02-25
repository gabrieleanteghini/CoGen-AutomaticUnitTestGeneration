package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andIdNotBetweenTest {

    private AppointmentExample appointmentExample;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testAndIdNotBetween() {
        Criteria result = appointmentExample.andIdNotBetween(10, 20);
        
        // Assert the expected criteria value and verify the method chaining
        Criteria expected = /* your expected criteria value */;
        assertEquals(expected, result);
    }
}
