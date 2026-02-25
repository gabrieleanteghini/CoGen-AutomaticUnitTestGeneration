package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class deleteByPrimaryKeyTest {

    private UserMapper userMapper;

    @Before
    public void setUp() {
        userMapper = new UserMapperImpl(); // Replace with your implementation of UserMapper
    }

    @Test
    public void testDeleteByPrimaryKey() {
        UserKey key = new UserKey();
        // Set the necessary fields for the key (e.g. setId(), setKey(), etc.)
        // Replace with test data

        // Test if the record exists and can be deleted
        int result = userMapper.deleteByPrimaryKey(key);
        assertEquals(1, result);

        // Test if the record doesn't exist and returns 0
        int result2 = userMapper.deleteByPrimaryKey(nonExistingKey);
        assertEquals(0, result2);
    }
}
