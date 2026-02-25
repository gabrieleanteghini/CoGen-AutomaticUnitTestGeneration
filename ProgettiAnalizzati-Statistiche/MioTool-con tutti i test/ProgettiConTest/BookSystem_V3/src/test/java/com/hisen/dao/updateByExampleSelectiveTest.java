package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class updateByExampleSelectiveTest {

    @Test
    void testUpdateByExampleSelective() {
        UserInfoMapper userInfoMapper = new UserInfoMapperImpl();
        UserInfo userInfo = new UserInfo();
        userInfo.setId(1);
        userInfo.setName("John");
        UserInfoExample example = new UserInfoExample();
        int result = userInfoMapper.updateByExampleSelective(userInfo, example);
        assertEquals(1, result);
    }

    @Test
    void testUpdateByExampleSelective_WhenNoMatchingRecords_ThenReturnZero() {
        UserInfoMapper userInfoMapper = new UserInfoMapperImpl();
        UserInfo userInfo = new UserInfo();
        userInfo.setId(1);
        userInfo.setName("John");
        UserInfoExample example = new UserInfoExample();
        example.createCriteria().andIdEqualTo(99);
        int result = userInfoMapper.updateByExampleSelective(userInfo, example);
        assertEquals(0, result);
    }

    @Test
    void testUpdateByExampleSelective_WhenUpdatingMultipleRecords_ThenReturnCountOfUpdatedRecords() {
        UserInfoMapper userInfoMapper = new UserInfoMapperImpl();
        UserInfo userInfo = new UserInfo();
        userInfo.setName("John");
        UserInfoExample example = new UserInfoExample();
        example.createCriteria().andNameLike("%John%");
        int result = userInfoMapper.updateByExampleSelective(userInfo, example);
        assertTrue(result > 0);
    }
}
