package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andRealReturnTimeIsNullTest {
    
    @Test
    public void testAndRealReturnTimeIsNull() {
        // Arrange
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        
        // Act
        AppointmentExample.Criteria result = criteria.andRealReturnTimeIsNull();
        
        // Assert
        assertSame(criteria, result);
        assertNotNull(criteria.getCriteria());
        assertEquals(1, criteria.getCriteria().size());
        assertEquals("real_return_time is null", criteria.getCriteria().get(0));
    }
}
