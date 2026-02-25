package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andRealReturnTimeLessThanTest {

    @Test
    public void testAndRealReturnTimeLessThan() {
        AppointmentExample.Criteria criteria = new AppointmentExample().andRealReturnTimeLessThan(null);
        assertNotNull(criteria);
        
        // Add assertion or test logic here
        // ...
    }
}
