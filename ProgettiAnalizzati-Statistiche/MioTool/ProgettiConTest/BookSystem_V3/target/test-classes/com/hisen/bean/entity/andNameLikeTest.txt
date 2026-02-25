package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andNameLikeTest {

    private UserInfoExample example;

    @Before
    public void setUp() {
        example = new UserInfoExample();
    }

    @Test
    public void testAndNameLike() {
        Criteria result = example.andNameLike("example");
        assertNotNull(result);
    }
}
