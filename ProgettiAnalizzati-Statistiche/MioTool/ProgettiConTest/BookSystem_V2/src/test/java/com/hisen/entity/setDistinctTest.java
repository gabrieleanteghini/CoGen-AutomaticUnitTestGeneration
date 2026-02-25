package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.AppointmentExample;

public class setDistinctTest {

    @Test
    public void testSetDistinct() {
        AppointmentExample appointmentExample = new AppointmentExample();

        // Test case 1: Setting distinct to true
        appointmentExample.setDistinct(true);
        assertTrue(appointmentExample.isDistinct());

        // Test case 2: Setting distinct to false
        appointmentExample.setDistinct(false);
        assertFalse(appointmentExample.isDistinct());
    }
}
