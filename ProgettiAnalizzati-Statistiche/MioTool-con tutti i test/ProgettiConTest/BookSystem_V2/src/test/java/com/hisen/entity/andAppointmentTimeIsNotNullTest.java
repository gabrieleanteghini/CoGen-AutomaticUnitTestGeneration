package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andAppointmentTimeIsNotNullTest {

    private AppointmentExample example;

    @Before
    public void setUp() {
        example = new AppointmentExample();
    }

    @Test
    public void shouldReturnCriteriaInstance() {
        Criteria criteria = example.andAppointmentTimeIsNotNull();
        assertNotNull(criteria);
        assertTrue(criteria instanceof Criteria);
    }
}
