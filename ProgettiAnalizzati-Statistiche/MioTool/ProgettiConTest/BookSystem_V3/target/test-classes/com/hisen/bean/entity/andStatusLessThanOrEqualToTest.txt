package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andStatusLessThanOrEqualToTest {

    @Test
    public void testAndStatusLessThanOrEqualTo() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        int value = 10;
        AppointmentExample.Criteria result = criteria.andStatusLessThanOrEqualTo(value);
        assertEquals(criteria, result);
    }
}
