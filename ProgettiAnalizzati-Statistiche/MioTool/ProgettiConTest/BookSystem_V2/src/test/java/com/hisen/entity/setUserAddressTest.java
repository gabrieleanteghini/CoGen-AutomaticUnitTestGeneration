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

public class setUserAddressTest {

    private User user;

    @Before
    public void setUp() {
        user = new User();
    }

    @Test
    public void testSetUserAddress() {
        // Test with non-null value
        user.setUserAddress("123 Main St");
        assertEquals("123 Main St", user.getUserAddress());

        // Test with null value
        user.setUserAddress(null);
        assertNull(user.getUserAddress());

        // Test with empty string
        user.setUserAddress("");
        assertEquals("", user.getUserAddress());


        // Test with a long address
        String longAddress = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, "
                + "sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. "
                + "Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi "
                + "ut aliquip ex ea commodo consequat.";
        user.setUserAddress(longAddress);
        assertEquals(longAddress, user.getUserAddress());

        // Additional tests if needed
    }
}
