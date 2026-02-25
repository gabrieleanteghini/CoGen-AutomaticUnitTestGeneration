package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class updateByExampleTest {

    private UserInfoMapper userInfoMapper;

    @Before
    void setUp() {
        userInfoMapper = new UserInfoMapperImpl(); // Replace with the actual implementation class
    }

    @Test
    void testUpdateByExample() {
        UserInfo record = new UserInfo();
        record.setId(1); // Replace with the actual id
        record.setName("New Name"); // Replace with the new name
        UserInfoExample example = new UserInfoExample();
        example.createCriteria().andNameEqualTo("Old Name"); // Replace with the old name
        
        int result = userInfoMapper.updateByExample(record, example);
        
        // Verify that the update was successful
        assertTrue(result > 0);
        
        // Verify that the record has been updated
        UserInfo updatedRecord = userInfoMapper.selectByPrimaryKey(1); // Replace with the actual id
        assertEquals("New Name", updatedRecord.getName()); // Replace with the updated field
        
        // Verify that no other records have been updated
        UserInfoExample checkExample = new UserInfoExample();
        checkExample.createCriteria().andNameEqualTo("Old Name");
        List<UserInfo> checkRecords = userInfoMapper.selectByExample(checkExample);
        assertEquals(0, checkRecords.size());
    }
}
