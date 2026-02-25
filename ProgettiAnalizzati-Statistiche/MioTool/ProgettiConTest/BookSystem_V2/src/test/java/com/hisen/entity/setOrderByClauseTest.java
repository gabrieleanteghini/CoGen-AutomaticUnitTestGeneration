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

public class setOrderByClauseTest {

    @Test
    public void testSetOrderByClause() {
        AppointmentExample appointmentExample = new AppointmentExample();
        appointmentExample.setOrderByClause("name ASC");
        assertEquals("name ASC", appointmentExample.getOrderByClause());
    }
}
