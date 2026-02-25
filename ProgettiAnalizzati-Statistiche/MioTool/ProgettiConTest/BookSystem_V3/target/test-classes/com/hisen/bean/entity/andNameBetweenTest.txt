package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andNameBetweenTest {

    @Test
    public void testAndNameBetween() {
        UserInfoExample example = new UserInfoExample();
        UserInfoExample.Criteria result = example.andNameBetween("value1", "value2");
        
        // Add your assertion statements here
        assertEquals("value1", result.getValue1());
        assertEquals("value2", result.getValue2());
        assertEquals("name between", result.getCriterion());
        assertEquals("name", result.getProperty());
    }
}
