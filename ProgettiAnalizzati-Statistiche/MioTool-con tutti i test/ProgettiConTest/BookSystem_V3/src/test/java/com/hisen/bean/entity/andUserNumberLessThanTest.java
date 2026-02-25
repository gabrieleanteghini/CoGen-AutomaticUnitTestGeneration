package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNumberLessThanTest {

    private AppointmentExample appointmentExample;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testAndUserNumberLessThan() {
        Criteria criteria = appointmentExample.andUserNumberLessThan(10);
        assertNotNull(criteria);
        // Add additional assertions here if necessary
    }
}
