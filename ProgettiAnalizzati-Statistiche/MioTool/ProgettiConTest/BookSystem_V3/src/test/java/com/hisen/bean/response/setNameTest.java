package com.hisen.bean.response;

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

import com.hisen.bean.entity.Appointment;
import com.hisen.bean.entity.AppointmentExample.Criteria;

public class setNameTest {

    private UserLoginResponse response;

    @Before
    public void setUp() {
        response = new UserLoginResponse();
    }

    @Test
    public void testSetName() {
        // Test when name is null
        response.setName(null);
        assertNull(response.getName());

        // Test when name is empty
        response.setName("");
        assertEquals("", response.getName());

        // Test when name is not null or empty
        String name = "John Doe";
        response.setName(name);
        assertEquals(name, response.getName());
    }
}
