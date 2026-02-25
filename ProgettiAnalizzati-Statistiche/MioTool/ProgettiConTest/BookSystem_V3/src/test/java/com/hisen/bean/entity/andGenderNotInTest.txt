package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andGenderNotInTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndGenderNotIn() {
        List<Integer> values = Arrays.asList(1, 2, 3);
        Criteria result = userInfoExample.andGenderNotIn(values);

        assertNotNull(result);
        // add assertions for the expected behavior of the "andGenderNotIn" method
        // ...
    }
}
