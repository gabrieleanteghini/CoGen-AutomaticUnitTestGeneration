package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andBookIdIsNotNullTest {

    @Test
    public void testAndBookIdIsNotNull() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        AppointmentExample.Criteria result = criteria.andBookIdIsNotNull();
        assertNotNull(result);
        assertEquals(criteria, result);
    }

}
