package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andUserStateNotEqualToTest {

    @Test
    public void testAndUserStateNotEqualTo() {
        UserInfoExample example = new UserInfoExample();
        Criteria criteria = example.andUserStateNotEqualTo(1);
        
        // Add your assertions here
        
        // Example:
        assertEquals("user_state <>", criteria.getTerms().get(0).getField());
        assertEquals(1, criteria.getTerms().get(0).getValue());
        assertEquals("userState", criteria.getTerms().get(0).getProperty());
    }
}
