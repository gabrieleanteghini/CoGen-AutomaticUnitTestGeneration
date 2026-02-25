package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNumberGreaterThanOrEqualToTest {

    @Test
    public void testAndUserNumberGreaterThanOrEqualTo() {
        // Test case 1
        AppointmentExample.Criteria criteria = new AppointmentExample().andUserNumberGreaterThanOrEqualTo(10);
        assertNotNull(criteria);
        assertEquals("user_number >=", criteria.getCriteria(), "User number should be greater than or equal to 10");

        // Test case 2
        criteria = new AppointmentExample().andUserNumberGreaterThanOrEqualTo(0);
        assertEquals("user_number >=", criteria.getCriteria(), "User number should be equal to 0");
    }
}
