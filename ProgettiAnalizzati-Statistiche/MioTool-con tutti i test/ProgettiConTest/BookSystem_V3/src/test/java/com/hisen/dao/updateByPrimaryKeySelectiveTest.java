package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import com.hisen.bean.entity.UserInfo;

public class updateByPrimaryKeySelectiveTest {

    // TODO: Initialize UserInfoMapper instance and any other necessary objects

    @Test
    public void testUpdateByPrimaryKeySelective() {
        // TODO: Create a UserInfo object and set its properties
        UserInfo user = new UserInfo();
        user.setId(1);
        user.setName("John");
        user.setAge(30);

        // TODO: Call the updateByPrimaryKeySelective() method
        int result = userInfoMapper.updateByPrimaryKeySelective(user);

        // TODO: Assert the return value
        assertEquals(1, result);

        // TODO: Assert the updated UserInfo object properties
        UserInfo updatedUser = userInfoMapper.selectByPrimaryKey(1);
        assertEquals("John", updatedUser.getName());
        assertEquals(30, updatedUser.getAge());
    }

    @Test
    public void testUpdateByPrimaryKeySelectiveWithNullValues() {
        // TODO: Create a UserInfo object with null values
        UserInfo user = new UserInfo();
        user.setId(2);

        // TODO: Call the updateByPrimaryKeySelective() method
        int result = userInfoMapper.updateByPrimaryKeySelective(user);

        // TODO: Assert the return value
        assertEquals(1, result);

        // TODO: Assert the updated UserInfo object properties
        UserInfo updatedUser = userInfoMapper.selectByPrimaryKey(2);
        assertEquals(null, updatedUser.getName());
        assertEquals(0, updatedUser.getAge());
    }

    @Test
    public void testUpdateByPrimaryKeySelectiveWithNonExistingId() {
        // TODO: Create a UserInfo object with a non-existing id
        UserInfo user = new UserInfo();
        user.setId(100);
        user.setName("Jane");
        user.setAge(25);

        // TODO: Call the updateByPrimaryKeySelective() method
        int result = userInfoMapper.updateByPrimaryKeySelective(user);

        // TODO: Assert the return value
        assertEquals(0, result);
    }
}
