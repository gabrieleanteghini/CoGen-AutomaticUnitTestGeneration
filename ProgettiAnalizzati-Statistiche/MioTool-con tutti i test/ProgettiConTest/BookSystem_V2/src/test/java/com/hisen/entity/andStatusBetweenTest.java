package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andStatusBetweenTest {

    private AppointmentExample appointmentExample;

    @Before
    void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    void andStatusBetween_Should_Return_Criteria_Object() {
        // Arrange
        Integer value1 = 1;
        Integer value2 = 2;

        // Act
        Criteria criteria = appointmentExample.andStatusBetween(value1, value2);

        // Assert
        assertNotNull(criteria);
        assertEquals(AppointmentExample.Criteria.class, criteria.getClass());
    }
}
