package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.Date;

public class andRealReturnTimeLessThanOrEqualToTest {

    @Test
    public void testAndRealReturnTimeLessThanOrEqualTo() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        Date value = new Date();
        
        AppointmentExample.Criteria result = criteria.andRealReturnTimeLessThanOrEqualTo(value);
        
        assertSame(criteria, result);
        // Add additional assertions here
    }
}
