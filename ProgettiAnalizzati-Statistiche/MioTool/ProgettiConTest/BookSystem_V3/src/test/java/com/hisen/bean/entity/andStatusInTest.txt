package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

public class andStatusInTest {
    
    @Test
    public void testAndStatusIn() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        
        // Test with empty list
        List<Integer> emptyList = new ArrayList<>();
        AppointmentExample.Criteria result1 = criteria.andStatusIn(emptyList);
        assertSame(criteria, result1, "Should return the same instance of Criteria");

        // Test with non-empty list
        List<Integer> values = Arrays.asList(1, 2, 3);
        AppointmentExample.Criteria result2 = criteria.andStatusIn(values);
        assertSame(criteria, result2, "Should return the same instance of Criteria");
        
        // Additional test cases can be added here...
    }
    
}
