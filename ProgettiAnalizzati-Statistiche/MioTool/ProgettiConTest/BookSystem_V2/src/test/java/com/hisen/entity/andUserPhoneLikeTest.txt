package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Before;
import org.junit.jupiter.api.Test;

public class andUserPhoneLikeTest {

    private UserExample userExample;

    @Before
    public void setUp() {
        userExample = new UserExample();
    }

    @Test
    public void testAndUserPhoneLike() {
        Criteria criteria = userExample.andUserPhoneLike("1234567890");
        assertNotNull(criteria);
        // Add necessary assertions here
    }

}
