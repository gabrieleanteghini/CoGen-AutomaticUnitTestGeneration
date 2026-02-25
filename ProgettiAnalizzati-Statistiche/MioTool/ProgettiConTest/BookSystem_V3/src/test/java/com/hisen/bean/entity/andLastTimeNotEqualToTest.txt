package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andLastTimeNotEqualToTest {
    
    private UserInfoExample userInfoExample;
    
    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }
    
    @Test
    public void shouldSetCriteriaAndLastTimeNotEqualTo() {
        Date value = new Date();
        
        Criteria criteria = userInfoExample.andLastTimeNotEqualTo(value);
        
        assertNotNull(criteria);
        // Add additional assertions if necessary
    }
    
    @Test
    public void shouldSetCriteriaAndLastTimeNotEqualToForNullValue() {
        Criteria criteria = userInfoExample.andLastTimeNotEqualTo(null);
        
        assertNotNull(criteria);
        // Add additional assertions if necessary
    }
}
