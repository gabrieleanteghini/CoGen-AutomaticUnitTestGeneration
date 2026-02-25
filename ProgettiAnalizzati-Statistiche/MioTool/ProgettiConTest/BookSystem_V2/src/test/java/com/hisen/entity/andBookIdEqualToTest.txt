package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.Test;

import com.hisen.entity.AppointmentExample.Criteria;

public class andBookIdEqualToTest {

    @Test
    public void testAndBookIdEqualTo() {
        AppointmentExample example = new AppointmentExample();
        Criteria criteria = example.andBookIdEqualTo(5);
        
        // Add your assertions here
        // For example:
        assertNotNull(criteria);
        assertEquals(5, criteria.getBookId());
    }

}
