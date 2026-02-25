package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class updateByPrimaryKeyTest {
    
    private UserInfoMapper userInfoMapper;
    
    @Before
    public void setUp() {
        // Initialize your UserInfoMapper instance
        userInfoMapper = new UserInfoMapperImpl();
    }
    
    @Test
    public void testUpdateByPrimaryKey() {
        UserInfo record = new UserInfo();
        // Set values for the record
        
        // Call the method
        int result = userInfoMapper.updateByPrimaryKey(record);
        
        // Assert the result
        assertEquals(1, result);
    }
}
