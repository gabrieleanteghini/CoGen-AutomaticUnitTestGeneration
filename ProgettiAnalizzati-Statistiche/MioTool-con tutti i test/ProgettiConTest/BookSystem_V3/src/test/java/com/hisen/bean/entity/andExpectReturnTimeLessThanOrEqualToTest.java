package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class andExpectReturnTimeLessThanOrEqualToTest {

    @Test
    public void testAndExpectReturnTimeLessThanOrEqualTo() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        Date value = new Date(); // replace with appropriate test value
        
        AppointmentExample.Criteria result = criteria.andExpectReturnTimeLessThanOrEqualTo(value);
        
        assertNotNull(result);
        // Add additional assertions for the expected behavior of the method
    }

    @Test
    public void testAndExpectReturnTimeLessThanOrEqualTo_MatchingValue() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        Date value = new Date(2021, 1, 1);
    
        AppointmentExample.Criteria result = criteria.andExpectReturnTimeLessThanOrEqualTo(value);
    
        assertNotNull(result);
        assertEquals("expect_return_time <= '2021-01-01'", criteria.getConditions().get(0));
    }

    @Test
    public void testAndExpectReturnTimeLessThanOrEqualTo_NullValue() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        Date value = null;
    
        AppointmentExample.Criteria result = criteria.andExpectReturnTimeLessThanOrEqualTo(value);
    
        assertNotNull(result);
        assertEquals("expect_return_time <= NULL", criteria.getConditions().get(0));
    }

    @Test
    public void testAndExpectReturnTimeLessThanOrEqualTo_EmptyCriteria() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        Date value = new Date();
    
        AppointmentExample.Criteria result = criteria.andExpectReturnTimeLessThanOrEqualTo(value);
    
        assertNotNull(result);
        assertEquals("expect_return_time <= 'current_date'", criteria.getConditions().get(0));
    }
}
