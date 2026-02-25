package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andAgeNotInTest {
    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndAgeNotIn() {
        List<Integer> values = Arrays.asList(18, 20, 22);
        Criteria result = userInfoExample.andAgeNotIn(values);
        assertNotNull(result);
        // Add additional assertions for the returned Criteria object if necessary
    }
}
