package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserAddressBetweenTest {

    @Test
    public void testAndUserAddressBetween() {
        UserExample userExample = new UserExample();
        Criteria result = userExample.andUserAddressBetween("value1", "value2");

        assertNotNull(result);
        assertEquals("user_address between", result.getCriterion());
        assertEquals("value1", result.getValue1());
        assertEquals("value2", result.getValue2());
        assertEquals("userAddress", result.getProperty());
        assertSame(userExample, result);
    }
}
