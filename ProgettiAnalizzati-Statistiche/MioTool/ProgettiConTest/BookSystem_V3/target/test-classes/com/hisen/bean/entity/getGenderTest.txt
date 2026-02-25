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

public class getGenderTest {
    
    private UserInfo userInfo;
    
    @Before
    public void setUp() {
        userInfo = new UserInfo();
    }
    
    @Test
    public void testGetGender() {
        // Set the gender to 1
        userInfo.setGender(1);
        
        // Test if the returned gender is equal to the set gender
        assertEquals(1, userInfo.getGender());
        
        // Set the gender to 2
        userInfo.setGender(2);
        
        // Test if the returned gender is equal to the set gender
        assertEquals(2, userInfo.getGender());
        
        // Set the gender to null
        userInfo.setGender(null);
        
        // Test if the returned gender is null
        assertNull(userInfo.getGender());
    }
    
    @AfterEach
    public void tearDown() {
        userInfo = null;
    }
}
