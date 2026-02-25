package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserTypeNotBetweenTest {

    @Test
    public void testAndUserTypeNotBetween() {
        UserInfoExample.Criteria criteria = new UserInfoExample().andUserTypeNotBetween(1, 10);
        assertNotNull(criteria);
        
        // Add your assertions here
    }
}
