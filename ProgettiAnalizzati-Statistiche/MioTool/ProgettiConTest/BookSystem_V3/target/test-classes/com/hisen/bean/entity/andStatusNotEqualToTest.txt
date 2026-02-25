package com.hisen.bean.entity;

import com.hisen.bean.entity.AppointmentExample;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andStatusNotEqualToTest {

    @Test
    public void testAndStatusNotEqualTo() {
        AppointmentExample.Criteria criteria = new AppointmentExample().andStatusNotEqualTo(5);
        assertNotNull(criteria);
        assertEquals("status <>", criteria.getCriteria().get(0).getCondition());
        assertEquals(5, criteria.getCriteria().get(0).getValue());
        assertEquals("status", criteria.getCriteria().get(0).getProperty());
    }
    
}
