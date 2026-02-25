package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andExpectReturnTimeNotEqualToTest {

    @Test
    public void testAndExpectReturnTimeNotEqualTo() {
        AppointmentExample example = new AppointmentExample();
        Criteria criteria = example.andExpectReturnTimeNotEqualTo(new Date());
        
        assertNotNull(criteria);
        // add more assertions if needed
    }

    @Test
    public void testAndExpectReturnTimeNotEqualTo_NullValue() {
        AppointmentExample example = new AppointmentExample();
        Criteria criteria = example.andExpectReturnTimeNotEqualTo(null);
        
        assertNotNull(criteria);
        // add more assertions if needed to verify behavior with null value
    }

    @Test
    public void testAndExpectReturnTimeNotEqualTo_DifferentValue() {
        AppointmentExample example = new AppointmentExample();
        Date value = new Date();
        Criteria criteria = example.andExpectReturnTimeNotEqualTo(value);
        
        assertNotNull(criteria);
        // add more assertions if needed to verify behavior with a different value
    }

    @Test
    public void testAndExpectReturnTimeNotEqualTo_MultipleCalls() {
        AppointmentExample example = new AppointmentExample();
        Date value1 = new Date();
        Date value2 = new Date();
        Criteria criteria = example.andExpectReturnTimeNotEqualTo(value1)
                                   .andExpectReturnTimeNotEqualTo(value2);
        
        assertNotNull(criteria);
        // add more assertions if needed to verify behavior with multiple calls
    }
}
