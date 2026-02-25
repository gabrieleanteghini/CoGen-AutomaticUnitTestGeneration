package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class selectByPrimaryKeyTest {

    private UserInfoMapper userInfoMapper;

    @Before
    public void setUp() {
        userInfoMapper = new UserInfoMapper();
    }

    @Test
    public void testSelectByPrimaryKey() {
        // Test case 1: when id exists in the database
        Integer id1 = 1;
        UserInfo userInfo1 = userInfoMapper.selectByPrimaryKey(id1);
        assertNotNull(userInfo1);
        assertEquals(id1, userInfo1.getId());

        // Test case 2: when id does not exist in the database
        Integer id2 = 100;
        UserInfo userInfo2 = userInfoMapper.selectByPrimaryKey(id2);
        assertNull(userInfo2);

        // Additional test cases
        // Test case 3: when id is null
        Integer id3 = null;
        UserInfo userInfo3 = userInfoMapper.selectByPrimaryKey(id3);
        assertNull(userInfo3);
        
        // Test case 4: when id is negative
        Integer id4 = -1;
        UserInfo userInfo4 = userInfoMapper.selectByPrimaryKey(id4);
        assertNull(userInfo4);
        
        // Test case 5: when id is zero
        Integer id5 = 0;
        UserInfo userInfo5 = userInfoMapper.selectByPrimaryKey(id5);
        assertNull(userInfo5);
    }
}
