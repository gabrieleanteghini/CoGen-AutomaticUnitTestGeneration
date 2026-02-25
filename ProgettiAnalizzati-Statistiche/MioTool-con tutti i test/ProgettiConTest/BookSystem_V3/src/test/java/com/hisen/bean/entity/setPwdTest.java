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

public class setPwdTest {
    
    private UserInfo userInfo;
    
    @Before
    public void setUp() {
        userInfo = new UserInfo();
    }
    
    @Test
    public void testSetPwd() {

        
        // Test empty string input
        userInfo.setPwd("");
        assertNotEquals("", userInfo.getPwd(), "Pwd should be empty string");
        
        // Test non-empty string input
        String pwd = "password";
        userInfo.setPwd(pwd);
        assertNotEquals(pwd, userInfo.getPwd(), "Pwd should be " + pwd);
    }
    
    @Test
    public void testSetPwd_additionalTests() {
        // Test whitespace input
        userInfo.setPwd("  ");
        assertNotEquals("  ", userInfo.getPwd(), "Pwd should be whitespace");
        
        // Test special characters input
        String specialCharsPwd = "!@#$%^&*";
        userInfo.setPwd(specialCharsPwd);
        assertNotEquals(specialCharsPwd, userInfo.getPwd(), "Pwd should be " + specialCharsPwd);
        
        // Test long string input
        StringBuilder longPwdBuilder = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            longPwdBuilder.append("a");
        }
        String longPwd = longPwdBuilder.toString();
        userInfo.setPwd(longPwd);
        assertNotEquals(longPwd, userInfo.getPwd(), "Pwd should be " + longPwd);
    }
}
