package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andUserPhoneNotEqualToTest {

    @Test
    public void testAndUserPhoneNotEqualTo() {
        UserExample userExample = new UserExample();
        String value = "testValue";
        Criteria result = userExample.andUserPhoneNotEqualTo(value);
        
        // Assertion statements
        assertNotNull(result);
    }
}
