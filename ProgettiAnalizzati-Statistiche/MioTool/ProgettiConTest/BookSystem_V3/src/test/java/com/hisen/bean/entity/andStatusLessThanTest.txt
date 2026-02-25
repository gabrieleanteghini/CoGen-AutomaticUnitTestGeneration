package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andStatusLessThanTest {

    @Test
    public void testAndStatusLessThan() {
        AppointmentExample.Criteria criteria = new AppointmentExample().andStatusLessThan(5);
        assertNotNull(criteria);
        // Add more assertions here if needed
    }
}
