package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.Test;

public class getSecondValueTest {

    @Test
    public void testGetSecondValue() {
        AppointmentExample appointmentExample = new AppointmentExample();
        Object secondValue = appointmentExample.getSecondValue();
        assertNull(secondValue);
    }
}
