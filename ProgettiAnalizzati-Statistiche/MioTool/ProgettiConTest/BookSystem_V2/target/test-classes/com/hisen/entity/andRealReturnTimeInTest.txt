package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andRealReturnTimeInTest {

    @Test
    public void testAndRealReturnTimeIn() {
        AppointmentExample.ExampleCriteria criteria = new AppointmentExample.ExampleCriteria();
        List<Date> values = new ArrayList<>();

        // Test when values is null
        assertThrows(IllegalArgumentException.class, () -> criteria.andRealReturnTimeIn(null));

        // Test when values is empty
        assertDoesNotThrow(() -> criteria.andRealReturnTimeIn(values));
        assertEquals(0, criteria.getCriteria().size());

        // Test when values has elements
        values.add(new Date());
        values.add(new Date());
        assertDoesNotThrow(() -> criteria.andRealReturnTimeIn(values));
        assertEquals(1, criteria.getCriteria().size());
        AppointmentExample.Criterion criterion = criteria.getCriteria().get(0);
        assertEquals("real_return_time in", criterion.getCondition());
        assertEquals(values, criterion.getValue());
        assertNull(criterion.getProperty());
    }
}
