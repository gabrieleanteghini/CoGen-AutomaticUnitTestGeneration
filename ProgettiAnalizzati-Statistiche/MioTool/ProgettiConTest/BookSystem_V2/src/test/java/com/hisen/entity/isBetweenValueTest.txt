package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class isBetweenValueTest {

    @Test
    public void testIsBetweenValue() {
        AppointmentExample example = new AppointmentExample();

        boolean result = example.isBetweenValue();

        assertFalse(result);
        // add more assertions as necessary
    }
}
