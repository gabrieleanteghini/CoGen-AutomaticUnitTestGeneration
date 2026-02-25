package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andGenderNotBetweenTest {

    private UserInfoExample example;

    @Before
    public void setup() {
        example = new UserInfoExample();
    }

    @Test
    public void testAndGenderNotBetween() {
        Criteria criteria = example.andGenderNotBetween(1, 2);
        
        // Assert that the method returns a Criteria object
        assertNotNull(criteria);
        
        // Add assertions for any additional behavior or state you expect from the method
    }
}
