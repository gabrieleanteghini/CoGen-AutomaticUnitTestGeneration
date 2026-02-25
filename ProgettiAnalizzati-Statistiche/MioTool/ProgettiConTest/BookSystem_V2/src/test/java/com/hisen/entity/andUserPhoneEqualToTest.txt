package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserPhoneEqualToTest {

    @Test
    public void testAndUserPhoneEqualTo() {
        // Test case 1: value is not null
        Criteria criteria1 = new UserExample().andUserPhoneEqualTo("1234567890");
        assertEquals("user_phone =", criteria1.getCriteria(), "Failure in test case 1");

        // Test case 2: value is null
        Criteria criteria2 = new UserExample().andUserPhoneEqualTo(null);
        assertEquals("user_phone =", criteria2.getCriteria(), "Failure in test case 2");
    }
}
