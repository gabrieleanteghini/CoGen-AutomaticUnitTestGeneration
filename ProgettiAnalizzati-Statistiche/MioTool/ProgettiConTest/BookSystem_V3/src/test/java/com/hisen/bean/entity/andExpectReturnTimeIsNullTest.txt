package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andExpectReturnTimeIsNullTest {

    private AppointmentExample appointmentExample;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testAndExpectReturnTimeIsNull() {
        Criteria criteria = appointmentExample.andExpectReturnTimeIsNull();

        assertNull(criteria.getCriterion());
        assertSame(appointmentExample, criteria);
    }
}
