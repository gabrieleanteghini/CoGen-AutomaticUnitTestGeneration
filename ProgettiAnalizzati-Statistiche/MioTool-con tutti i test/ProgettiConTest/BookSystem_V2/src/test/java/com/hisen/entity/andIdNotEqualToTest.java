package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andIdNotEqualToTest {

    @Test
    public void testAndIdNotEqualTo() {
        AppointmentExample example = new AppointmentExample();
        Criteria criteria = example.andIdNotEqualTo(10);

        assertNotNull(criteria);
        // Add further assertions if needed
        // ...
    }
}
