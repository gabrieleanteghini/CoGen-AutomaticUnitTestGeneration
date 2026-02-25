package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andUserPhoneBetweenTest {

    private UserExample userExample = new UserExample();
    private Criteria criteria = new Criteria();

    @Test
    public void testAndUserPhoneBetween() {
        String value1 = "123";
        String value2 = "456";
        Criteria result = userExample.andUserPhoneBetween(value1, value2);

        assertEquals("user_phone between", result.getCriterion());
        assertEquals("userPhone", result.getField());

        assertEquals(value1, result.getValue1());
        assertEquals(value2, result.getValue2());
    }
}
