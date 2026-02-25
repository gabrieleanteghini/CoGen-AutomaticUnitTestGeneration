package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserTypeIsNullTest {

    @Test
    public void testAndUserTypeIsNull() {
        UserInfoExample.Criteria criteria = new UserInfoExample().andUserTypeIsNull();
        assertNotNull(criteria);
        // Add more assertions here
    }
}
