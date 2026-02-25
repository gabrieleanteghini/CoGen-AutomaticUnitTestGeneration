package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andStatusNotBetweenTest {
    
    private AppointmentExample example;
    
    @Before
    public void setUp() {
        example = new AppointmentExample();
    }
    
    @Test
    public void testAndStatusNotBetween() {
        Criteria result = example.andStatusNotBetween(5, 10);
        
        assertNotNull(result);
        // Add assertions for other expectations here
    }
    
}
