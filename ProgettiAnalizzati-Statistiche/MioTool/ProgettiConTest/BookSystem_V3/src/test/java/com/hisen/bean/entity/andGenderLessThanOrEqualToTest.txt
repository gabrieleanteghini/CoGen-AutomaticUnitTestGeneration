package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andGenderLessThanOrEqualToTest {
    
    @Test
    void testAndGenderLessThanOrEqualTo() {
        UserInfoExample userInfoExample = new UserInfoExample();
        Criteria criteria = userInfoExample.andGenderLessThanOrEqualTo(5);
        
        // Add your assertions here
        // For example:
        //assertEquals("expected value", criteria.getSomeValue());
    }
    
}
