package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andExpectReturnTimeGreaterThanOrEqualToTest {

    @Test
    public void testExpectReturnTimeGreaterThanOrEqualTo() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        Date value = new Date();

        AppointmentExample.Criteria result = criteria.andExpectReturnTimeGreaterThanOrEqualTo(value);

        assertNotNull(result);
        assertEquals("expect_return_time >=", result.getCriterion());
        assertEquals(value, result.getValue());
        assertEquals("expectReturnTime", result.getProperty());
    }
}
