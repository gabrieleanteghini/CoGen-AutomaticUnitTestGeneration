package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andStatusGreaterThanTest {

    @Test
    void testAndStatusGreaterThan() {
        // Arrange
        AppointmentExample appointmentExample = new AppointmentExample();

        // Act
        Criteria result = appointmentExample.andStatusGreaterThan(10);

        // Assert
        assertNotNull(result);
        // Add additional assertions here if necessary
    }
}
