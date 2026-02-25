package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNumberGreaterThanOrEqualToTest {

    @Test
    public void testAndUserNumberGreaterThanOrEqualTo() {
        AppointmentExample example = new AppointmentExample();
        Integer value = 10;
        
        Criteria criteria = example.andUserNumberGreaterThanOrEqualTo(value);
        
        assertNotNull(criteria);
        assertEquals(value, criteria.getValue());
        assertEquals("user_number >=", criteria.getCondition());
        assertEquals("userNumber", criteria.getProperty());
    }
}
