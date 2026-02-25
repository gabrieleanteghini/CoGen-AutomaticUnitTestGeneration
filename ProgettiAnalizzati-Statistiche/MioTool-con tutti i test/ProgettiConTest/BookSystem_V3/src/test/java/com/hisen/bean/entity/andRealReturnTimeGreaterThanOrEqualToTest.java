package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andRealReturnTimeGreaterThanOrEqualToTest {

    @Test
    public void testAndRealReturnTimeGreaterThanOrEqualTo() {
        AppointmentExample example = new AppointmentExample();
        Criteria criteria = example.andRealReturnTimeGreaterThanOrEqualTo(new Date());
        assertNotNull(criteria);
        // Add your other assertions here
    }
}
