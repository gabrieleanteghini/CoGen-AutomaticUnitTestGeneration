package com.hisen.bean.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.sql.Date;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.bean.entity.UserInfo;
import com.hisen.bean.entity.AppointmentExample.Criteria;

public class getUserTypeTest {
    private UserInfo userInfo;
    
    @Before
    public void setUp() {
        userInfo = new UserInfo();
    }
    
    @Test
    public void testGetUserType() {
        assertNull(userInfo.getUserType());
        
        Integer userType = 1;
        userInfo.setUserType(userType);
        
        assertEquals(userType, userInfo.getUserType());
    }
}
