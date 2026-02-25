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

import com.hisen.entity.User;

public class setUserNameTest {

    // Test case 1: Test setting a non-null username
    @Test
    public void testSetUserNameNonNull() {
        User user = new User();
        user.setUserName("John");
        assertEquals("John", user.getUserName());
    }

    // Test case 2: Test setting a null username
    @Test
    public void testSetUserNameNull() {
        User user = new User();
        user.setUserName(null);
        assertNull(user.getUserName());
    }

    // Test case 3: Test setting an empty username
    @Test
    public void testSetUserNameEmpty() {
        User user = new User();
        user.setUserName("");
        assertEquals("", user.getUserName());
    }
    
    // Test case 4: Test setting a username with leading/trailing spaces
    @Test
    public void testSetUserNameWithSpaces() {
        User user = new User();
        user.setUserName("  Lisa  ");
        assertEquals("Lisa", user.getUserName());
    }
    
    // Test case 5: Test setting a username with special characters
    @Test
    public void testSetUserNameWithSpecialCharacters() {
        User user = new User();
        user.setUserName("#John!");
        assertEquals("#John!", user.getUserName());
    }
}
