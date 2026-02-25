package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andUserNumberLessThanTest {

    @Test
    public void testAndUserNumberLessThan() {
        // Test case 1
        AppointmentExample.Criteria criteria1 = new AppointmentExample.Criteria();
        criteria1.andUserNumberLessThan(10);
        assertEquals("user_number <", criteria1.toString());
        assertEquals(10, criteria1.getUserNumber());

        // Test case 2
        AppointmentExample.Criteria criteria2 = new AppointmentExample.Criteria();
        criteria2.andUserNumberLessThan(5);
        assertEquals("user_number <", criteria2.toString());
        assertEquals(5, criteria2.getUserNumber());
    }

}
