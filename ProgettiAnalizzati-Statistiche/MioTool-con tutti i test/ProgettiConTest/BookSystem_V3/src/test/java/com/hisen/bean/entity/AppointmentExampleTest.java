package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class AppointmentExampleTest {

    @Test
    public void testAppointmentExampleNotNull() {
        AppointmentExample appointmentExample = new AppointmentExample();
        assertNotNull(appointmentExample);
    }

    @Test
    public void testAppointmentExampleOredCriteriaNotNull() {
        AppointmentExample appointmentExample = new AppointmentExample();
        assertNotNull(appointmentExample.getOredCriteria());
    }

    @Test
    public void testAppointmentExampleOredCriteriaIsEmpty() {
        AppointmentExample appointmentExample = new AppointmentExample();
        assertTrue(appointmentExample.getOredCriteria().isEmpty());
    }

    @Test
    public void testAddCriteria() {
        AppointmentExample appointmentExample = new AppointmentExample();
        appointmentExample.addCriteria(new AppointmentExample.Criteria());
        assertFalse(appointmentExample.getOredCriteria().isEmpty());
    }
}
