package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNameLessThanOrEqualToTest {

    @Test
    public void testAndUserNameLessThanOrEqualTo() {
        UserExample example = new UserExample();
        Criteria criteria = example.andUserNameLessThanOrEqualTo("test");
        
        // Assertions
        assertNotNull(criteria);
        // Additional assertions for the specific method
    }
}
