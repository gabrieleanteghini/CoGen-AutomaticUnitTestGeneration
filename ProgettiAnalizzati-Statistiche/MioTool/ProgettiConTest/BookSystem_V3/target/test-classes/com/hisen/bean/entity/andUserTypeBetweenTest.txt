package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserTypeBetweenTest {
    
    @Test
    public void testAndUserTypeBetween() {
        // Test case 1
        UserInfoExample.Criteria criteria1 = new UserInfoExample().andUserTypeBetween(1, 5);
        assertNotNull(criteria1);
        assertEquals("user_type between", criteria1.getField());
        assertEquals(1, criteria1.getValue1());
        assertEquals(5, criteria1.getValue2());
        assertEquals("userType", criteria1.getProperty());
        
        // Test case 2
        UserInfoExample.Criteria criteria2 = new UserInfoExample().andUserTypeBetween(-10, 10);
        assertNotNull(criteria2);
        assertEquals("user_type between", criteria2.getField());
        assertEquals(-10, criteria2.getValue1());
        assertEquals(10, criteria2.getValue2());
        assertEquals("userType", criteria2.getProperty());
    }
}
