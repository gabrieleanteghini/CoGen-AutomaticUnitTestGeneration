package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserAddressEqualToTest {

    @Test
    public void testAndUserAddressEqualTo() {
        UserExample userExample = new UserExample();
        Criteria criteria = userExample.andUserAddressEqualTo("123 Main Street");
        assertEquals("user_address =", criteria.getCondition());
        assertEquals("123 Main Street", criteria.getValue());
        assertEquals("userAddress", criteria.getColumn());
    }

    @Test
    public void testAndUserAddressEqualTo_NullValue() {
        UserExample userExample = new UserExample();
        Criteria criteria = userExample.andUserAddressEqualTo(null);
        assertEquals("user_address =", criteria.getCondition());
        assertNull(criteria.getValue());
        assertEquals("userAddress", criteria.getColumn());
    }

    @Test
    public void testAndUserAddressEqualTo_EmptyString() {
        UserExample userExample = new UserExample();
        Criteria criteria = userExample.andUserAddressEqualTo("");
        assertEquals("user_address =", criteria.getCondition());
        assertEquals("", criteria.getValue());
        assertEquals("userAddress", criteria.getColumn());
    }

    @Test
    public void testAndUserAddressEqualTo_WhitespaceString() {
        UserExample userExample = new UserExample();
        Criteria criteria = userExample.andUserAddressEqualTo("  ");
        assertEquals("user_address =", criteria.getCondition());
        assertEquals("  ", criteria.getValue());
        assertEquals("userAddress", criteria.getColumn());
    }

    @Test
    public void testAndUserAddressEqualTo_NonEmptyString() {
        UserExample userExample = new UserExample();
        Criteria criteria = userExample.andUserAddressEqualTo("456 Second Street");
        assertEquals("user_address =", criteria.getCondition());
        assertEquals("456 Second Street", criteria.getValue());
        assertEquals("userAddress", criteria.getColumn());
    }
}
