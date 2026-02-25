package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andExpectReturnTimeNotBetweenTest {

    @Test
    public void testAndExpectReturnTimeNotBetween() {
        AppointmentExample.Criteria criteria = new AppointmentExample().andExpectReturnTimeNotBetween(new Date(), new Date());

        assertNotNull(criteria);
        // Add more assertions as needed
    }

}
