package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserAddressGreaterThanTest {

    private UserExample userExample;
    private Criteria criteria;

    @Before
    public void setUp() {
        userExample = new UserExample();
        criteria = new Criteria();
    }

    @Test
    public void testUserAddressGreaterThan() {
        String value = "exampleValue";
        Criteria result = userExample.andUserAddressGreaterThan(value);

        assertNotNull(result);
        assertEquals("user_address >", criteria.getCondition());
        assertEquals(value, criteria.getValue());
        assertEquals("userAddress", criteria.getProperty());
    }

    @Test
    public void testUserAddressGreaterThanWithNullValue() {
        String value = null;
        Criteria result = userExample.andUserAddressGreaterThan(value);

        assertNotNull(result);
        assertEquals("user_address >", criteria.getCondition());
        assertNull(criteria.getValue());
        assertEquals("userAddress", criteria.getProperty());
    }

    @Test
    public void testUserAddressGreaterThanWithEmptyValue() {
        String value = "";
        Criteria result = userExample.andUserAddressGreaterThan(value);

        assertNotNull(result);
        assertEquals("user_address >", criteria.getCondition());
        assertEquals("", criteria.getValue());
        assertEquals("userAddress", criteria.getProperty());
    }
}
