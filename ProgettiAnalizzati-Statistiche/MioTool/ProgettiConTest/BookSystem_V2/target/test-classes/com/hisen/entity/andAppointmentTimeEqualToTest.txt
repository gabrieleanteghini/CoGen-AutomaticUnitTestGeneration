package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;
import org.junit.jupiter.api.*;

public class andAppointmentTimeEqualToTest {
    
    private AppointmentExample appointmentExample;
    
    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }
    
    @Test
    public void testAndAppointmentTimeEqualTo() {
        Criteria criteria = appointmentExample.andAppointmentTimeEqualTo(new Date());
        // Add your assertions here
    }

}
