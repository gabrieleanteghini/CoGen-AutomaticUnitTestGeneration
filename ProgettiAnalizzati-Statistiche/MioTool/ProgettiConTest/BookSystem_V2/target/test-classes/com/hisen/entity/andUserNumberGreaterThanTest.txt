package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNumberGreaterThanTest {
    private AppointmentExample appointmentExample;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testAndUserNumberGreaterThan() {
        Criteria criteria = appointmentExample.andUserNumberGreaterThan(10);

        // Add your assertions here
        // assertEquals(...);
        // assertTrue(...);
        // assertNotNull(...);
        // ...
    }
}
