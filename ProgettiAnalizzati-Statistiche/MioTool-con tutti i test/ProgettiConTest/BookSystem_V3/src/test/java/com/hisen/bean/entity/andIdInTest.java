package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Before;
import org.junit.jupiter.api.Test;

public class andIdInTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndIdIn() {
        List<Integer> values = Arrays.asList(1, 2, 3);
        Criteria criteria = userInfoExample.andIdIn(values);
        assertNotNull(criteria);
        // Add additional assertions to verify the expected behavior of the method
    }
}
