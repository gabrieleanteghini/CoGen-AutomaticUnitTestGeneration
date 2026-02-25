package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andPwdIsNotNullTest {

    @Test
    public void testAndPwdIsNotNull() {
        UserInfoExample userInfoExample = new UserInfoExample();
        Criteria criteria = userInfoExample.andPwdIsNotNull();
        assertNotNull(criteria);
        // Add more assertions here if needed
    }

}
