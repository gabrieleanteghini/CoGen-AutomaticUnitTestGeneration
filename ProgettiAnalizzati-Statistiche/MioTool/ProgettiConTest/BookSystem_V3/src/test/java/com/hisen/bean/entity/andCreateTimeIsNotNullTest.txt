package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andCreateTimeIsNotNullTest {

    @Test
    public void testAndCreateTimeIsNotNull() {
        UserInfoExample.Criteria criteria = new UserInfoExample().andCreateTimeIsNotNull();
        
        // Assertion code here
        
        // Example assertion
        assertNotNull(criteria);
    }
}
