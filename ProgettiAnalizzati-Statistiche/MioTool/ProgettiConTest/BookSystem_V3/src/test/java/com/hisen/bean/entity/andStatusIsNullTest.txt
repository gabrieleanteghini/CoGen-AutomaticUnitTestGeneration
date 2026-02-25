package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andStatusIsNullTest {
    @Test
    public void testAndStatusIsNull() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        AppointmentExample.Criteria result = criteria.andStatusIsNull();
        assertNotNull(result);
        // Add additional assertions if needed
    }
}
