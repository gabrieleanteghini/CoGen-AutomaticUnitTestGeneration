package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import com.hisen.bean.entity.AppointmentExample.Criteria;

public class andUserNumberNotEqualToTest {
    
    private AppointmentExample.Criteria criteria;
    
    @Before
    void setUp() {
        criteria = new AppointmentExample.Criteria();
    }
    
    @Test
    void andUserNumberNotEqualTo_ShouldSetCorrectCriterion() {
        Integer value = 10;
        
        AppointmentExample.Criteria result = criteria.andUserNumberNotEqualTo(value);
        
        assertNotNull(result);
        assertSame(criteria, result);
        // Add more assertions here if necessary
    }
    
    // Add more test methods here if necessary
}
