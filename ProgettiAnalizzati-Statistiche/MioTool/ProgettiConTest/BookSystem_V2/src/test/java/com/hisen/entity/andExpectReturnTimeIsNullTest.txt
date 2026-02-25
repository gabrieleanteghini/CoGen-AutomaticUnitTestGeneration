package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andExpectReturnTimeIsNullTest {

    private AppointmentExample instance;

    @Before
    public void setUp() {
        instance = new AppointmentExample();
    }

    @Test
    public void testAndExpectReturnTimeIsNull() {
        Criteria result = instance.andExpectReturnTimeIsNull();
        assertNotNull(result);
        // add more assertions here if necessary
    }
    
    @Test
    public void testAndExpectReturnTimeIsNull_additionalScenario() {
        Criteria criteria = new Criteria();
        criteria.setExpectReturnTime(null);
        AppointmentExample example = new AppointmentExample();
        example.setCriteria(criteria);
        
        Criteria result = example.andExpectReturnTimeIsNull();
        assertNotNull(result);
    }
}
