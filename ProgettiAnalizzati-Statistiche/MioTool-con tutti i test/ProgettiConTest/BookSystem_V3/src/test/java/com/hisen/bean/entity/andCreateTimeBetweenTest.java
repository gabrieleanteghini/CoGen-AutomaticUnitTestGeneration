package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andCreateTimeBetweenTest {
    
    private UserInfoExample userInfoExample;
    
    @Before
    void setUp() {
        userInfoExample = new UserInfoExample();
    }
    
    @Test
    void testAndCreateTimeBetween() {
        Date value1 = null;
        Date value2 = null;
        Criteria result = userInfoExample.andCreateTimeBetween(value1, value2);
        assertNull(result);
        
        value1 = new Date();
        value2 = null;
        result = userInfoExample.andCreateTimeBetween(value1, value2);
        assertNotNull(result);
        
        value1 = null;
        value2 = new Date();
        result = userInfoExample.andCreateTimeBetween(value1, value2);
        assertNotNull(result);
        
        value1 = new Date();
        value2 = new Date(System.currentTimeMillis() + 1000);
        result = userInfoExample.andCreateTimeBetween(value1, value2);
        assertNotNull(result);
        
        value1 = new Date(System.currentTimeMillis() + 1000);
        value2 = new Date();
        result = userInfoExample.andCreateTimeBetween(value1, value2);
        assertNull(result);
        
        value1 = null;
        value2 = new Date();
        result = userInfoExample.andCreateTimeBetween(value1, value2);
        assertNotNull(result);
        
        value1 = new Date();
        value2 = new Date(System.currentTimeMillis() - 1000);
        result = userInfoExample.andCreateTimeBetween(value1, value2);
        assertNull(result);
        
        value1 = new Date();
        value2 = value1;
        result = userInfoExample.andCreateTimeBetween(value1, value2);
        assertNotNull(result);
        
        value1 = new Date();
        value2 = new Date(value1.getTime());
        result = userInfoExample.andCreateTimeBetween(value1, value2);
        assertNotNull(result);
        
        value1 = null;
        value2 = null;
        result = userInfoExample.andCreateTimeBetween(value1, value2);
        assertNull(result);
        
        value1 = new Date(123456789);
        value2 = new Date(123456789);
        result = userInfoExample.andCreateTimeBetween(value1, value2);
        assertNotNull(result);
  
    }
    
}
