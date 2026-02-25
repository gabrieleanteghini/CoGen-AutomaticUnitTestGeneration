package com.hisen.entity;

// your code
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andIdGreaterThanOrEqualToTest {

    @Test
    public void testAndIdGreaterThanOrEqualTo() {
        AppointmentExample.Criteria criteria = new AppointmentExample().andIdGreaterThanOrEqualTo(10);
        assertNotNull(criteria);
        // Add assertions for the expected behavior of the method
    }
}
