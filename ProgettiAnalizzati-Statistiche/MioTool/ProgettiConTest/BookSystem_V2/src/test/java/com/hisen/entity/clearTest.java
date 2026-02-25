package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.AppointmentExample;
import com.hisen.entity.Book;

public class clearTest {
    private AppointmentExample appointmentExample;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testClear() {
        appointmentExample.clear();
        assertNull(appointmentExample.getOrderByClause());
        assertFalse(appointmentExample.isDistinct());
    }
      /** 
    @Test
    public void testClear_WhenOrderCriteriaNotEmpty() {
        appointmentExample.addOrderCriteria("name");
        appointmentExample.clear();
        assertNull(appointmentExample.getOredCriteria());
        assertFalse(appointmentExample.isDistinct());
    }

    @Test
    public void testClear_WhenDistinctIsTrue() {
        appointmentExample.setDistinct(true);
        appointmentExample.clear();
        assertNull(appointmentExample.getOredCriteria());
        assertFalse(appointmentExample.isDistinct());
    }

    @Test
    public void testClear_WhenOrderCriteriaNotEmptyAndDistinctIsTrue() {
        appointmentExample.addOrderCriteria("name");
        appointmentExample.setDistinct(true);
        appointmentExample.clear();
        assertNull(appointmentExample.getOredCriteria());
        assertFalse(appointmentExample.isDistinct());
    }
        */
}
