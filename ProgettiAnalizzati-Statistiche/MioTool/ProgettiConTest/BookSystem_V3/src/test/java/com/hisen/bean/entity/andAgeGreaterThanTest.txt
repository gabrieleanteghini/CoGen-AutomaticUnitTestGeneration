package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andAgeGreaterThanTest {
    
    private UserInfoExample userInfoExample;
    
    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndAgeGreaterThan() {
        Criteria result = userInfoExample.andAgeGreaterThan(10);
        
        // assertion statements
        assertNotNull(result);
        // add more assertion statements as needed
    }
}
