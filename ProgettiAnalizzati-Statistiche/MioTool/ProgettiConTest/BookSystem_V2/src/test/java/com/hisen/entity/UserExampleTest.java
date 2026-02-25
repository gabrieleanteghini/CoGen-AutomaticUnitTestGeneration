package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.sql.Date;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.UserExample;

public class UserExampleTest {
    
    @Test
    public void testUserExample() {
        UserExample userExample = new UserExample();
        assertNotNull(userExample);
    }
    
    @Test
    public void testUserExampleNotNull() {
        UserExample userExample = new UserExample();
        assertNotNull(userExample);
    }

    @Test
    public void testUserExampleCriteriaNotNull() {
        UserExample userExample = new UserExample();
        assertNotNull(userExample.oredCriteria);
    }

    @Test
    public void testUserExampleCriteriaEmpty() {
        UserExample userExample = new UserExample();
        assertTrue(userExample.oredCriteria.isEmpty());
    }

    @Test
    public void testUserExampleCriteriaSize() {
        UserExample userExample = new UserExample();
        assertEquals(0, userExample.oredCriteria.size());
    }

}
