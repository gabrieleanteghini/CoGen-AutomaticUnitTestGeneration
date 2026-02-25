package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andRealReturnTimeGreaterThanTest {

    @Test
    public void testAndRealReturnTimeGreaterThan() {
        AppointmentExample example = new AppointmentExample();
        Date value = new Date();

        Criteria result = example.andRealReturnTimeGreaterThan(value);

        assertNotNull(result);
        // Add more assertions as needed
    }
}
