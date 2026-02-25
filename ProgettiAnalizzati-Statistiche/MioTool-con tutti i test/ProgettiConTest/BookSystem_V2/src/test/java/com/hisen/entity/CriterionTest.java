package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.Test;

public class CriterionTest {
    
    @Test
    public void testCriterionConstructor() {
        // Prepare input
        String condition = "some condition";
        Object value = new Object();
        Object secondValue = new Object();

        // Execute method
        AppointmentExample.Criterion criterion = new AppointmentExample.Criterion(condition, value, secondValue);

        // Verify output
        assertNotNull(criterion);
        assertEquals(condition, criterion.getCondition());
        assertEquals(value, criterion.getValue());
        assertEquals(secondValue, criterion.getSecondValue());
    }
    
}
