package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andPwdInTest {

    @Test
    public void testAndPwdIn() {
        UserInfoExample example = new UserInfoExample();
        Criteria criteria = example.andPwdIn(null);
        
        // Test with null values
        assertNull(criteria, "Criteria should be null when values are null");
        
        // Test with non-null values
        criteria = example.andPwdIn(List.of("pwd1", "pwd2"));
        assertNotNull(criteria, "Criteria should not be null");
    }
}
