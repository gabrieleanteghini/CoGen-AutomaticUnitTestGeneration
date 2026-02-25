package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andUserStateGreaterThanOrEqualToTest {

    @Test
    public void testAndUserStateGreaterThanOrEqualTo() {
        UserInfoExample example = new UserInfoExample();
        // Test case 1: value = 0
        example.andUserStateGreaterThanOrEqualTo(0);
        // Assertions for test case 1
        // Add your assertions here
        
        // Test case 2: value = -1
        example.andUserStateGreaterThanOrEqualTo(-1);
        // Assertions for test case 2
        // Add your assertions here
        
        // Test case 3: value = 1
        example.andUserStateGreaterThanOrEqualTo(1);
        // Assertions for test case 3
        // Add your assertions here
    }

}
