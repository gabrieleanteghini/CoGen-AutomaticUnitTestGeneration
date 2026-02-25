package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andRealReturnTimeBetweenTest {
    private AppointmentExample appointmentExample;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testAndRealReturnTimeBetween() {
        // Scenario 1: value1 is before value2
        Date value1 = new Date(1629964800000L); // 2021-08-26T00:00:00Z
        Date value2 = new Date(1630305600000L); // 2021-08-31T00:00:00Z

        AppointmentExample.Criteria result = appointmentExample.andRealReturnTimeBetween(value1, value2);

        assertNotNull(result);
        // Add your specific assertions for the result if necessary

        // Scenario 2: value2 is before value1
        value1 = new Date(1630305600000L); // 2021-08-31T00:00:00Z
        value2 = new Date(1629964800000L); // 2021-08-26T00:00:00Z

        result = appointmentExample.andRealReturnTimeBetween(value1, value2);

        assertNotNull(result);
        // Add your specific assertions for the result if necessary

        // Scenario 3: value1 is equal to value2
        value1 = new Date(1630305600000L); // 2021-08-31T00:00:00Z
        value2 = new Date(1630305600000L); // 2021-08-31T00:00:00Z

        result = appointmentExample.andRealReturnTimeBetween(value1, value2);

        assertNotNull(result);
        // Add your specific assertions for the result if necessary
    }
}
