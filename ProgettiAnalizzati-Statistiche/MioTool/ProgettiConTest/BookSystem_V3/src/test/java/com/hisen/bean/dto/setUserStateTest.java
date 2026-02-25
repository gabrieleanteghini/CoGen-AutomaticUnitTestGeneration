package com.hisen.bean.dto;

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

public class setUserStateTest {

    @Test
    public void testSetUserState() {
        UserInfoLoginDto userInfo = new UserInfoLoginDto();
        
        // Test with a positive user state value
        Integer userState = 1;
        userInfo.setUserState(userState);
        assertEquals(userState, userInfo.getUserState());
        
        // Test with a negative user state value
        userState = -1;
        userInfo.setUserState(userState);
        assertEquals(userState, userInfo.getUserState());
        
        // Test with zero user state value
        userState = 0;
        userInfo.setUserState(userState);
        assertEquals(userState, userInfo.getUserState());
    }
}
