package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andBookIdBetweenTest {

    private AppointmentExample appointmentExample;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testAndBookIdBetween() {
        Integer value1 = 1;
        Integer value2 = 10;
        Criteria criteria = appointmentExample.andBookIdBetween(value1, value2);
        
        // Your assertions here
        assertNotNull(criteria);
        // Add more assertions as needed
    }

}
