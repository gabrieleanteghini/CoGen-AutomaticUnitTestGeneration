package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andRealReturnTimeLessThanTest {

    @Test
    public void testAndRealReturnTimeLessThan() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        Date value = new Date(); // set the value as per your requirement
        
        AppointmentExample.Criteria result = criteria.andRealReturnTimeLessThan(value);
        
        assertEquals(criteria, result);
        // add more assertions as needed
    }
}
