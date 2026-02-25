package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andNameGreaterThanTest {

    private UserInfoExample example;

    @Before
    public void setUp() {
        example = new UserInfoExample();
    }

    @Test
    public void testAndNameGreaterThan() {
        String value = "example";

        Criteria criteria = example.andNameGreaterThan(value);

        assertNotNull(criteria);
        assertEquals("name >", criteria.getProperty());
        assertEquals(value, criteria.getValue());
        assertEquals("name", criteria.getColumn());
    }

    @Test
    public void testAndNameGreaterThan_NullValue() {
        String value = null;

        Criteria criteria = example.andNameGreaterThan(value);

        assertNotNull(criteria);
        assertEquals("name >", criteria.getProperty());
        assertEquals(value, criteria.getValue());
        assertEquals("name", criteria.getColumn());
    }

    @Test
    public void testAndNameGreaterThan_EmptyValue() {
        String value = "";

        Criteria criteria = example.andNameGreaterThan(value);

        assertNotNull(criteria);
        assertEquals("name >", criteria.getProperty());
        assertEquals(value, criteria.getValue());
        assertEquals("name", criteria.getColumn());
    }
}
