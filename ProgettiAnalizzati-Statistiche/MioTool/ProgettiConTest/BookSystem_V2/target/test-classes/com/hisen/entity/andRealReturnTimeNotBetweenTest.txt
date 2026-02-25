package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andRealReturnTimeNotBetweenTest {
    
    @Test
    public void testAndRealReturnTimeNotBetween() {
        AppointmentExample.Criteria criteria = new AppointmentExample().andRealReturnTimeNotBetween(null, null);
        assertNull(criteria.andRealReturnTimeNotBetween(null, null), "Should return null");

        // Add your assertions here
    }
}
