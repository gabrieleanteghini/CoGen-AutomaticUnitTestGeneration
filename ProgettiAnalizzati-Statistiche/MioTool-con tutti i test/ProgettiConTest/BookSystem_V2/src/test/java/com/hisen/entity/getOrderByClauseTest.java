package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.AppointmentExample;
import com.hisen.entity.Book;

public class getOrderByClauseTest {

    @Test
    public void testGetOrderByClause() {
        AppointmentExample appointmentExample = new AppointmentExample();
        String expected = null; // Replace with the expected value
        String actual = appointmentExample.getOrderByClause();
        assertEquals(expected, actual);
    }

}
