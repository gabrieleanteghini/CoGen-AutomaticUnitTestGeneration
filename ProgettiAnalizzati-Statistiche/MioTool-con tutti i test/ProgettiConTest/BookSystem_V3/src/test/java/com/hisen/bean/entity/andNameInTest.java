package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andNameInTest {

    @Test
    public void testAndNameIn() {
        UserInfoExample userInfoExample = new UserInfoExample();
        Criteria criteria = userInfoExample.andNameIn(values);
        
        assertNotNull(criteria);
        // Add more assertions here as needed
    }
}
