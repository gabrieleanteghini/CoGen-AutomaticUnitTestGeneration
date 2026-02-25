package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserTypeLessThanOrEqualToTest {

    @Test
    public void testAndUserTypeLessThanOrEqualTo() {
        UserInfoExample userInfoExample = new UserInfoExample();
        Criteria result = userInfoExample.andUserTypeLessThanOrEqualTo(10);
        assertNotNull(result);
        // add additional assertions if necessary
    }
}
