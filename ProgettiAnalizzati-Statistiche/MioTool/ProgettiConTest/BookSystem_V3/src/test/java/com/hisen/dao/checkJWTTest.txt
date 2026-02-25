package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class checkJWTTest {

    UserInfoMapper userInfoMapper = new UserInfoMapperImpl(); // Change this to the implementation of the UserInfoMapper interface

    @Test
    public void testCheckJWT() {
        String name = "testName";

        // test 1: valid name
        String result = userInfoMapper.checkJWT(name);
        assertNotNull(result);
        // add assertions for the expected result

        // test 2: null name
        name = null;
        result = userInfoMapper.checkJWT(name);
        assertNull(result);
        // add assertions for the expected result
    }
}
