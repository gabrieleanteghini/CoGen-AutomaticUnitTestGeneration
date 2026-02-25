package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andNameNotLikeTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }
    
    @Test
    public void testAndNameNotLike() {
        Criteria result = userInfoExample.andNameNotLike("test");
        assertNotNull(result);
        // Additional assertions, if necessary
    }
    
}
