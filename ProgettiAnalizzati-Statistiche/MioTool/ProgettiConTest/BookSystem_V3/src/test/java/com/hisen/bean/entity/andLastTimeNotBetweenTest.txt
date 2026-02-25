package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andLastTimeNotBetweenTest {

    UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndLastTimeNotBetween() {
        // Existing test code
    }

    @Test
    public void testAndLastTimeNotBetweenWithNullValues() {
        Criteria criteria = userInfoExample.andLastTimeNotBetween(null, null);
        assertNotNull(criteria);
    }

    @Test
    public void testAndLastTimeNotBetweenWithValue1Null() {
        Date value2 = new Date(); // Provide appropriate date value
        
        Criteria criteria = userInfoExample.andLastTimeNotBetween(null, value2);
        assertNotNull(criteria);
    }

    @Test
    public void testAndLastTimeNotBetweenWithValue2Null() {
        Date value1 = new Date(); // Provide appropriate date value
        
        Criteria criteria = userInfoExample.andLastTimeNotBetween(value1, null);
        assertNotNull(criteria);
    }
}
