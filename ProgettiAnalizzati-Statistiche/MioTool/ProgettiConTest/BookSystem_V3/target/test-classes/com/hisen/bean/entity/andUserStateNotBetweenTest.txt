package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserStateNotBetweenTest {

    private UserInfoExample example;

    @Before
    public void setUp() {
        example = new UserInfoExample();
    }

    @Test
    public void testAndUserStateNotBetween() {
        Criteria criteria = example.andUserStateNotBetween(1, 5);

        assertEquals("user_state not between", criteria.getGeneratedCriterion());
        assertEquals(1, criteria.getGeneratedValue1());
        assertEquals(5, criteria.getGeneratedValue2());
        assertEquals("userState", criteria.getGeneratedProperty());
        assertSame(example, criteria.getReturnValue());
    }

}
