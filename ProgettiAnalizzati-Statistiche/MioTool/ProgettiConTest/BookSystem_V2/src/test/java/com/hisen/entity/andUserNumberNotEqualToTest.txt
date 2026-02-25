package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNumberNotEqualToTest {

    @Test
    public void testAndUserNumberNotEqualTo() {
        AppointmentExample appointmentExample = new AppointmentExample();
        Criteria criteria = appointmentExample.andUserNumberNotEqualTo(10);
        assertNotNull(criteria);
        // Additional assertions or verifications if necessary
    }
}
