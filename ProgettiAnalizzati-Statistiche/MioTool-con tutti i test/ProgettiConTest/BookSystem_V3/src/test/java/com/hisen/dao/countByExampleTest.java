package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;

import com.hisen.bean.entity.UserInfoExample;
import org.junit.jupiter.api.Test;

public class countByExampleTest {

    @Test
    void countByExample_shouldReturnExpectedCount() {
        // Arrange
        UserInfoMapper userInfoMapper = new UserInfoMapperImpl();
        UserInfoExample example = new UserInfoExample();
        
        // Act
        int count = userInfoMapper.countByExample(example);
        
        // Assert
        assertEquals(expectedCount, count);
    }
}
