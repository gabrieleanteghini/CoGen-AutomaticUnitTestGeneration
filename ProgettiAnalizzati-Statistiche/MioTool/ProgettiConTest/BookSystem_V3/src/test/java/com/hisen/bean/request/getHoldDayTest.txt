package com.hisen.bean.request;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class getHoldDayTest {
    @Test
    void getHoldDay() {
        // Given
        AppointmentRequest appointmentRequest = new AppointmentRequest();
        String holdDay = "Monday";
        appointmentRequest.setHoldDay(holdDay);

        // When
        String result = appointmentRequest.getHoldDay();

        // Then
        assertEquals(holdDay, result);
    }
}
