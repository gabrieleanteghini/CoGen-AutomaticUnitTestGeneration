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

import com.hisen.bean.entity.AppointmentExample.Criteria;

public class andAgeEqualToTest {
    
    private UserInfoExample userInfoExample;
    
    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }
    
    @Test
    public void testAndAgeEqualTo() {
        Criteria criteria = userInfoExample.andAgeEqualTo(25);
        assertNotNull(criteria, "Criteria should not be null");
        
        // Add your assertions here
        // For example:
        // assertEquals(25, criteria.<Integer>getValue(), "The value should be 25");
        // assertEquals("age", criteria.getProperty(), "The property should be 'age'");
        // assertEquals("=", criteria.getCondition(), "The condition should be '='");
    }
}
