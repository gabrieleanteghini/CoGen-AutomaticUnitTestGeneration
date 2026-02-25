package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andNameNotInTest {

    private UserInfoExample userInfoExample;
    
    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }
    
    @Test
    public void testAndNameNotIn() {
        List<String> values = new ArrayList<>();
        values.add("John");
        values.add("Jane");
        
        Criteria criteria = userInfoExample.andNameNotIn(values);

        assertNotNull(criteria);
        // Add assertions for the expected behavior of the method
    }
}
