package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andGenderLessThanTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndGenderLessThan() {
        Criteria criteria = userInfoExample.andGenderLessThan(10);

        assertNotNull(criteria);
        assertEquals("gender <", criteria.getParameter());
        assertEquals(Integer.valueOf(10), criteria.getValue());
        assertEquals("gender", criteria.getProperty());
    }
}
