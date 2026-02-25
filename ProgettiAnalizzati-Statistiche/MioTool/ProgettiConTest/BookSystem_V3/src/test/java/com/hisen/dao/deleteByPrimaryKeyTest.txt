package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class deleteByPrimaryKeyTest {

    private UserInfoMapper userInfoMapper;

    @Before
    void setUp() {
        // Initialize userInfoMapper object (replace with your actual implementation)
        userInfoMapper = new UserInfoMapperImpl();
    }

    @AfterEach
    void tearDown() {
        // Clean up resources if needed
    }

    @Test
    void deleteByPrimaryKey_ShouldDeleteExistingRecord() {
        // Arrange
        Integer id = 1;

        // Act
        int result = userInfoMapper.deleteByPrimaryKey(id);

        // Assert
        assertEquals(1, result);
    }

    @Test
    void deleteByPrimaryKey_ShouldNotDeleteNonExistingRecord() {
        // Arrange
        Integer id = 999;

        // Act
        int result = userInfoMapper.deleteByPrimaryKey(id);

        // Assert
        assertEquals(0, result);
    }

    @Test
    void deleteByPrimaryKey_ShouldDeleteRecordWithMultipleOccurrences() {
        // Arrange
        Integer id = 3;

        // Act
        int result = userInfoMapper.deleteByPrimaryKey(id);

        // Assert
        assertEquals(2, result);
    }
}
