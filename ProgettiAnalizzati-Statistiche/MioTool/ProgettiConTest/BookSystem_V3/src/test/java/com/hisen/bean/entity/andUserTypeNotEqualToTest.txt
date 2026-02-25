package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserTypeNotEqualToTest {
    
    @Test
    public void testAndUserTypeNotEqualTo() {
        UserInfoExample userInfoExample = new UserInfoExample();
        Criteria criteria = userInfoExample.andUserTypeNotEqualTo(1);
        
        assertNotNull(criteria);
        // Add more assertions as needed to verify the functionality
    }
    
}
