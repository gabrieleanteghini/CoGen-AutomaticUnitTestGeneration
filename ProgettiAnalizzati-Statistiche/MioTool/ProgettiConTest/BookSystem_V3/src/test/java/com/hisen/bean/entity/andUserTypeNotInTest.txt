package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserTypeNotInTest {

    @Test
    public void testAndUserTypeNotIn() {
        UserInfoExample example = new UserInfoExample();
        List<Integer> values = new ArrayList<>();
        values.add(1);
        values.add(2);
        
        Criteria result = example.andUserTypeNotIn(values);
        
        assertNotNull(result);
        // Add additional assertions if needed
    }
}
