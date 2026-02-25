package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Before;
import org.junit.jupiter.api.Test;

import java.util.Date;

public class andAppointmentTimeNotBetweenTest {

    private AppointmentExample example;

    @Before
    void setUp() {
        example = new AppointmentExample();
    }

    @Test
    void andAppointmentTimeNotBetween_shouldAddCriterionWithCorrectParameters() {
        Date value1 = new Date();
        Date value2 = new Date();

        Criteria criteria = example.andAppointmentTimeNotBetween(value1, value2);

        // Validate that addCriterion method is called with the expected parameters
        assertEquals("appointment_time not between", criteria.getLastCriterionKey());
        assertEquals(value1, criteria.getLastCriterionValue1());
        assertEquals(value2, criteria.getLastCriterionValue2());
        assertEquals("appointmentTime", criteria.getLastCriterionProperty());
        assertEquals(example, criteria.getLastCriterionReturnThis());
    }
}
