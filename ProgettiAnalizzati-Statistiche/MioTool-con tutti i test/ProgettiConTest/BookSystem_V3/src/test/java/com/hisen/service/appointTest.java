package com.hisen.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class appointTest {

    AppointmentService appointmentService;

    @Before
    void setUp() {
        appointmentService = new AppointmentServiceImpl();
    }

    @Test
    void testAppoint() {
        AppointmentRequest record = new AppointmentRequest();
        // Add necessary data to the record object

        int result = appointmentService.appoint(record);

        assertEquals(0, result);
        // Add more assertions based on your requirements
    }

    @AfterEach
    void tearDown() {
        // Clean up resources if necessary
    }
}
