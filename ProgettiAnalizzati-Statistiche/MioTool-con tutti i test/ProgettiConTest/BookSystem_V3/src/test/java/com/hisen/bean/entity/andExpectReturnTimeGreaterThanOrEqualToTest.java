package com.hisen.bean.entity;

// your code
import com.hisen.bean.entity.AppointmentExample;
import org.junit.jupiter.api.Test;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class andExpectReturnTimeGreaterThanOrEqualToTest {

    @Test
    public void testAndExpectReturnTimeGreaterThanOrEqualTo() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        Date value = new Date();
        
        AppointmentExample.Criteria result = criteria.andExpectReturnTimeGreaterThanOrEqualTo(value);
        
        assertNotNull(result);
        assertEquals(criteria, result);
    }
}
