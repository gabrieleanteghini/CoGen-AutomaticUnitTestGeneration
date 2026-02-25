package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andNameIsNotNullTest {

    @Test
    public void testAndNameIsNotNull() {
        // Test case 1
        UserInfoExample example = new UserInfoExample();
        UserInfoExample.Criteria criteria = example.andNameIsNotNull();
        assertNotNull(criteria);
        // Add more test cases if necessary
    }
}
