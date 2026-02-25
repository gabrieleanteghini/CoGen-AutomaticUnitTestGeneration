package com.hisen.bean.request;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setHoldDayTest {

    private AppointmentRequest appointmentRequest;

    @Before
    void setUp() {
        appointmentRequest = new AppointmentRequest();
    }

    @Test
    void setHoldDay_shouldSetHoldDay() {
        // Arrange
        String holdDay = "Monday";

        // Act
        appointmentRequest.setHoldDay(holdDay);

        // Assert
        assertEquals(holdDay, appointmentRequest.getHoldDay());
    }

    @Test
    void setHoldDay_shouldReplaceExistingHoldDay() {
        // Arrange
        appointmentRequest.setHoldDay("Monday");
        String newHoldDay = "Tuesday";

        // Act
        appointmentRequest.setHoldDay(newHoldDay);

        // Assert
        assertEquals(newHoldDay, appointmentRequest.getHoldDay());
    }

}
