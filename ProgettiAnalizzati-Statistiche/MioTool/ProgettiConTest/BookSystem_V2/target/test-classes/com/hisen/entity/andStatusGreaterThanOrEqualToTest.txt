package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andStatusGreaterThanOrEqualToTest {

    @Test
    public void testAndStatusGreaterThanOrEqualTo() {
        Criteria criteria = new AppointmentExample().andStatusGreaterThanOrEqualTo(10);
        
        // Add your assertions here
        
        // Example assertion:
        assertNotNull(criteria);
    }
}
