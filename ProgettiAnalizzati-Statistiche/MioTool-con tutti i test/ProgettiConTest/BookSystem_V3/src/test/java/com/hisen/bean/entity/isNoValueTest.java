package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class isNoValueTest {
    
    @Test
    public void testIsNoValueTrue() {
        UserInfoExample userInfo = new UserInfoExample();
        assertTrue(userInfo.isNoValue());
    }
    
    @Test
    public void testIsNoValueFalse() {
        UserInfoExample userInfo = new UserInfoExample();
        assertFalse(userInfo.isNoValue());
    }
}
