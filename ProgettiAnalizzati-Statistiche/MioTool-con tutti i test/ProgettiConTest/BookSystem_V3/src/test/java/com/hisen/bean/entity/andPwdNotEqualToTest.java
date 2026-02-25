package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andPwdNotEqualToTest {

    @Test
    public void testAndPwdNotEqualTo() {
        UserInfoExample example = new UserInfoExample();
        String value = "testValue";
        Criteria criteria = example.andPwdNotEqualTo(value);
        
        assertNotNull(criteria);
        // Add additional assertions here if necessary
    }
}
