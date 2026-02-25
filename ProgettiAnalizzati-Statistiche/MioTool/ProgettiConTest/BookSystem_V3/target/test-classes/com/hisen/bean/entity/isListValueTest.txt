package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import com.hisen.bean.entity.*;

public class isListValueTest {
    private UserInfoExample userInfoExample;
    
    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }
    
    @Test
    public void testIsListValue() {
        // Case: listValue is true
        userInfoExample.setListValue(true);
        assertTrue(userInfoExample.isListValue());
        
        // Case: listValue is false
        userInfoExample.setListValue(false);
        assertFalse(userInfoExample.isListValue());
    }
}
