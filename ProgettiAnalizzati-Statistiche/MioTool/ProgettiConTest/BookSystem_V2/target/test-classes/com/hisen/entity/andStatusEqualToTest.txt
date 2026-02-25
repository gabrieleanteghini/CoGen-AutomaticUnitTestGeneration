package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andStatusEqualToTest {

    private AppointmentExample appointmentExample;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testAndStatusEqualTo() {
        Criteria criteria = appointmentExample.andStatusEqualTo(10);
        // add assertions here to validate the expected behavior
    }

}
