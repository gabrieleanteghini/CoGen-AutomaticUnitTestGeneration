package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andIdNotBetweenTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }
    
    @Test
    public void testAndIdNotBetween() {
        Criteria result = userInfoExample.andIdNotBetween(10, 20);
        assertNotNull(result);
        // Add any additional assertions specific to the method's logic
    }

}
