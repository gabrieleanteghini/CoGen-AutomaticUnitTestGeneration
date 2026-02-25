package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andNameNotEqualToTest {

    @Test
    public void testAndNameNotEqualTo() {
        UserInfoExample example = new UserInfoExample();
        Criteria criteria = example.andNameNotEqualTo("John");
        
        assertEquals("name <>", criteria.getProperty());
        assertEquals("John", criteria.getValue());
        assertEquals("name", criteria.getField());
    }
    
}
