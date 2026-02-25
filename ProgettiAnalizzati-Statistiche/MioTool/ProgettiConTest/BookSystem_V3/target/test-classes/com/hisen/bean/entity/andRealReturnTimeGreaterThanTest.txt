package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andRealReturnTimeGreaterThanTest {

    @Test
    public void testAndRealReturnTimeGreaterThan() {
        // Test case 1: value is null
        Criteria criteria1 = new AppointmentExample().andRealReturnTimeGreaterThan(null);
        // assertion
        assertEquals("real_return_time >", criteria1.getCriterion());
        assertNull(criteria1.getPropertyValue());
        assertNull(criteria1.getPropertyName());

        // Test case 2: value is not null
        Date value = new Date();
        Criteria criteria2 = new AppointmentExample().andRealReturnTimeGreaterThan(value);
        // assertion
        assertEquals("real_return_time >", criteria2.getCriterion());
        assertEquals(value, criteria2.getPropertyValue());
        assertEquals("realReturnTime", criteria2.getPropertyName());
    }
}
