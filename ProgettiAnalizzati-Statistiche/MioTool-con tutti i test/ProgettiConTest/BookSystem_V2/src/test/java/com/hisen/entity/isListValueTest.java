package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class isListValueTest {

    private AppointmentExample example;

    @Before
    public void setUp() {
        example = new AppointmentExample();
    }

    @Test
    public void testIsListValue() {
        boolean result = example.isListValue();
        assertEquals(expected, result);
    }
    
    @Test
    public void testIsListValueWhenListValueIsTrue() {
        example.setListValue(true);
        boolean result = example.isListValue();
        assertTrue(result);
    }
    
    @Test
    public void testIsListValueWhenListValueIsFalse() {
        example.setListValue(false);
        boolean result = example.isListValue();
        assertFalse(result);
    }

}
