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

public class setGenderTest {

    @Test
    public void testSetGender() {
        UserInfo userInfo = new UserInfo();
        
        // Test when gender is null
        Integer gender = null;
        userInfo.setGender(gender);
        assertNull(userInfo.getGender());
        
        // Test when gender is a positive number
        gender = 1;
        userInfo.setGender(gender);
        assertEquals(gender, userInfo.getGender());
        
        // Test when gender is a negative number
        gender = -1;
        userInfo.setGender(gender);
        assertEquals(gender, userInfo.getGender());
        
        // Test when gender is zero
        gender = 0;
        userInfo.setGender(gender);
        assertEquals(gender, userInfo.getGender());
    }
}
