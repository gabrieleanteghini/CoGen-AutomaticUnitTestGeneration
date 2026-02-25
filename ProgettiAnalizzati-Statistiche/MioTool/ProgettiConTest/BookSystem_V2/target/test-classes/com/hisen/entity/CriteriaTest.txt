package com.hisen.entity;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.Test;

import com.hisen.entity.AppointmentExample.Criteria;

public class CriteriaTest {

    @Test
    void testCriteria() {
        AppointmentExample appointment = new AppointmentExample();
        assertNotNull(appointment);
    }

    @Test
    public void testProtectedCriteriaConstructor() {
        Criteria criteria = new Criteria();
        assertNotNull(criteria);
    }
}
