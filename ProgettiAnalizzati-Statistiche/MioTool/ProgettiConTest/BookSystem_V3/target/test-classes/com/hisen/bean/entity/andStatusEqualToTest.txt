package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andStatusEqualToTest {

    private AppointmentExample.Criteria criteria;

    @Before
    public void setUp() {
        criteria = new AppointmentExample().createCriteria();
    }

    @Test
    public void testAndStatusEqualTo() {
        Integer value = 1;
        AppointmentExample.Criteria result = criteria.andStatusEqualTo(value);
        assertSame(criteria, result, "Returned criteria instance should be the same");
        // Add assertions specific to this method
        // ...
    }

}
