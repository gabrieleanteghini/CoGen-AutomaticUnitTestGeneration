package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class updateByExampleTest {

    private UserMapper userMapper;

    @Before
    void setUp() {
        userMapper = new UserMapperImpl();
    }

    @Test
    void testUpdateByExample() {
        User user = new User();
        user.setName("John Doe");
        user.setAge(25);
        UserExample example = new UserExample();
        UserExample.Criteria criteria = example.createCriteria();
        criteria.andIdEqualTo(1234);
        int result = userMapper.updateByExample(user, example);
        assertEquals(1, result);
    }

    @Test
    void testUpdateByExampleWithNullRecord() {
        UserExample example = new UserExample();
        UserExample.Criteria criteria = example.createCriteria();
        criteria.andIdEqualTo(1234);
        int result = userMapper.updateByExample(null, example);
        assertEquals(0, result);
    }

    @Test
    void testUpdateByExampleWithEmptyExample() {
        User user = new User();
        user.setName("John Doe");
        user.setAge(25);
        UserExample example = new UserExample();
        int result = userMapper.updateByExample(user, example);
        assertEquals(0, result);
    }

    @Test
    void testUpdateByExampleWithNoMatchingCriteria() {
        User user = new User();
        user.setName("John Doe");
        user.setAge(25);
        UserExample example = new UserExample();
        UserExample.Criteria criteria = example.createCriteria();
        criteria.andIdEqualTo(9999);
        int result = userMapper.updateByExample(user, example);
        assertEquals(0, result);
    }
}
