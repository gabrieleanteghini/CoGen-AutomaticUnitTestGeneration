package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andExpectReturnTimeIsNotNullTest {

    private AppointmentExample appointmentExample;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testAndExpectReturnTimeIsNotNull() {
        Criteria criteria = appointmentExample.andExpectReturnTimeIsNotNull();
        assertNotNull(criteria);
        // add more assertions if needed
    }
}
