package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserIdIsNotNullTest {

    @Test
    public void testAndUserIdIsNotNull() {
        UserExample example = new UserExample();
        Criteria criteria = example.andUserIdIsNotNull();
        
        // Add your assertions here
        
        assertNotNull(criteria);
    }
}
