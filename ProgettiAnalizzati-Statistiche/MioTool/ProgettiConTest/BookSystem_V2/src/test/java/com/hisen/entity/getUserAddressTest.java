package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.User;

public class getUserAddressTest {
    
    @Test
    public void testGetUserAddress() {
        User user = new User();
        assertNull(user.getUserAddress());
        
        String address = "123 Main St";
        user.setUserAddress(address);
        assertEquals(address, user.getUserAddress());
        
        String newAddress = "456 Elm St";
        user.setUserAddress(newAddress);
        assertEquals(newAddress, user.getUserAddress());
    }
}
