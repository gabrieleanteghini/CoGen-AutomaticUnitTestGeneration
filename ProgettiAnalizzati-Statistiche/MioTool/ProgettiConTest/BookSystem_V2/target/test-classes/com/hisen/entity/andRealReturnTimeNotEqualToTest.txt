package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andRealReturnTimeNotEqualToTest {
    
    private AppointmentExample appointmentExample;

    @Before
    void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    void testAndRealReturnTimeNotEqualTo() {
        Criteria criteria = appointmentExample.andRealReturnTimeNotEqualTo(new Date());

        // Add your assertions here
        
    }
}
