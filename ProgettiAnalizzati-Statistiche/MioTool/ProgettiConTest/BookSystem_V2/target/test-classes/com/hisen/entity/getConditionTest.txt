package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class getConditionTest {

    private AppointmentExample appointmentExample;
    
    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testGetCondition() {
        String condition = appointmentExample.getCondition();
        assertNull(condition);
    }
    
    @Test
    public void testGetConditionNotNull() {
        appointmentExample.setCondition("Example");
        String condition = appointmentExample.getCondition();
        assertNotNull(condition);
    }
}
// your code
