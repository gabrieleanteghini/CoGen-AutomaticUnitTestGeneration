package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andExpectReturnTimeNotEqualToTest {

    @Test
    public void testExpectReturnTimeNotEqualTo() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();

        Date value = new Date();

        AppointmentExample.Criteria result = criteria.andExpectReturnTimeNotEqualTo(value);

        assertNotNull(result);
        assertEquals(criteria, result);
        assertEquals("expect_return_time <>", criteria.getCriterion());
        assertEquals(value, criteria.getValue());
        assertEquals("expectReturnTime", criteria.getCondition());
    }
}
