package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andAppointmentTimeLessThanTest {

    @Test
    public void testAndAppointmentTimeLessThan() {
        AppointmentExample appointmentExample = new AppointmentExample();
        Criteria criteria = appointmentExample.andAppointmentTimeLessThan(new Date());
        assertEquals(appointmentExample, criteria);
    }

}
