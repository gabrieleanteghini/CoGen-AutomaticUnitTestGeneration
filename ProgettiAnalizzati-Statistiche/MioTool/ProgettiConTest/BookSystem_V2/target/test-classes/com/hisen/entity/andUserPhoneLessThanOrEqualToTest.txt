package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserPhoneLessThanOrEqualToTest {
    
    private UserExample userExample;
    
    @Before
    public void setUp() {
        userExample = new UserExample();
    }
    
    @Test
    public void testAndUserPhoneLessThanOrEqualTo() {
        Criteria result = userExample.andUserPhoneLessThanOrEqualTo("1234567890");
        Criteria expected = // Add your expected Criteria object here
        assertEquals(expected, result);
    }
    
}
