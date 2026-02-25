package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andPwdNotBetweenTest {
    
    @Test
    public void testAndPwdNotBetween() {
        UserInfoExample.Criteria criteria = new UserInfoExample().andPwdNotBetween("value1", "value2");
        
        assertNotNull(criteria, "Criteria should not be null");

        // Add your assertions here
        
    }
}
