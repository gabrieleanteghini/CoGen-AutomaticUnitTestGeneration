package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class andUpdateTimeNotInTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testUpdateTimeNotIn() {
        List<Date> values = new ArrayList<>();
        // add test values to the list

        UserInfoExample.Criteria result = userInfoExample.andUpdateTimeNotIn(values);

        // assert the expected result
        // e.g., assertNotNull(result);
    }
    
    // Additional tests
    @Test
    public void testUpdateTimeNotInWithNullValues() {
        List<Date> values = null;
        UserInfoExample.Criteria result = userInfoExample.andUpdateTimeNotIn(values);
        
        // assert the expected result
    }
    
    @Test
    public void testUpdateTimeNotInWithEmptyValues() {
        List<Date> values = new ArrayList<>();
        UserInfoExample.Criteria result = userInfoExample.andUpdateTimeNotIn(values);
        
        // assert the expected result
    }
    
    @Test
    public void testUpdateTimeNotInWithValues() {
        List<Date> values = new ArrayList<>();
        values.add(new Date());
        values.add(new Date());
        values.add(new Date());
        UserInfoExample.Criteria result = userInfoExample.andUpdateTimeNotIn(values);
        
        // assert the expected result
    }
}
