package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andGenderEqualToTest {
    
    @Test
    public void testAndGenderEqualTo() {
        UserInfoExample.Criteria criteria = new UserInfoExample.Criteria();
        Integer value = 1; // Set a sample value
        
        UserInfoExample.Criteria result = criteria.andGenderEqualTo(value);
        
        assertNotNull(result);
        // Add more assertions based on your testing requirements
    }
}
