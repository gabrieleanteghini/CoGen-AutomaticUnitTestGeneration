package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.Test;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

import com.hisen.entity.UserExample.Criteria;

public class createCriteriaTest {
    private AppointmentExample appointmentExample;

    @Before
    public void setup() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testCreateCriteria_WhenNoOredCriteriaExist() {
        Criteria expectedCriteria = appointmentExample.createCriteriaInternal();
        Criteria actualCriteria = appointmentExample.createCriteria();

        assertEquals(1, appointmentExample.getOredCriteria().size());
        assertEquals(expectedCriteria, actualCriteria);
    }

    @Test
    public void testCreateCriteria_WhenOredCriteriaExist() {
        Criteria criteria = new Criteria();
        appointmentExample.getOredCriteria().add(criteria);

        Criteria expectedCriteria = appointmentExample.createCriteriaInternal();
        Criteria actualCriteria = appointmentExample.createCriteria();
        
        assertEquals(2, appointmentExample.getOredCriteria().size());
        assertEquals(expectedCriteria, actualCriteria);
    }
    
    @Test
    public void testCreateCriteria_WhenNoOredCriteriaExistAnotherCase() {
        Criteria expectedCriteria = appointmentExample.createCriteriaInternal();
        Criteria actualCriteria = appointmentExample.createCriteria();

        assertEquals(1, appointmentExample.getOredCriteria().size());
        assertEquals(expectedCriteria, actualCriteria);
    }

    @Test
    public void testCreateCriteria_WhenOredCriteriaExistAnotherCase() {
        Criteria criteria = new Criteria();
        appointmentExample.getOredCriteria().add(criteria);

        Criteria expectedCriteria = appointmentExample.createCriteriaInternal();
        Criteria actualCriteria = appointmentExample.createCriteria();
        
        assertEquals(2, appointmentExample.getOredCriteria().size());
        assertEquals(expectedCriteria, actualCriteria);
    }
}
