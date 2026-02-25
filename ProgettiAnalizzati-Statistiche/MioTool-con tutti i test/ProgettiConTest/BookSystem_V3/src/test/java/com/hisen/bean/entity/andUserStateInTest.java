package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserStateInTest {
    
    @Test
    public void testAndUserStateIn() {
        UserInfoExample example = new UserInfoExample();
        
        List<Integer> values = new ArrayList<>();
        values.add(1);
        values.add(2);
        values.add(3);
        
        Criteria result = example.andUserStateIn(values);
        
        assertNotNull(result);
        // Add additional assertions if needed
    }
}
