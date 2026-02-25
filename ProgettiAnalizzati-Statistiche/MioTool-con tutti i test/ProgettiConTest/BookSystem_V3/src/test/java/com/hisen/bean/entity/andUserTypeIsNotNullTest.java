package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserTypeIsNotNullTest {
    
    @Test
    public void testAndUserTypeIsNotNull() {
        UserInfoExample.Criteria criteria = new UserInfoExample.Criteria();
        UserInfoExample.Criteria result = criteria.andUserTypeIsNotNull();
        
        assertNotNull(result);
        assertEquals(criteria, result);
    }
}
