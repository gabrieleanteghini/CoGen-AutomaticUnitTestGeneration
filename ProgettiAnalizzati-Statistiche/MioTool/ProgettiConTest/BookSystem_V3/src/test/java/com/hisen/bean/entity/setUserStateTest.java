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

public class setUserStateTest {

    @Test
    public void testSetUserState() {
        UserInfo userInfo = new UserInfo();
        
        // Set the user state to a specific value
        Integer userState = 1;
        userInfo.setUserState(userState);
        
        // Verify that the user state is set correctly
        assertEquals(userState, userInfo.getUserState());
        
        // Set the user state to null
        userInfo.setUserState(null);
        
        // Verify that the user state is set to null
        assertNull(userInfo.getUserState());
    }
}
