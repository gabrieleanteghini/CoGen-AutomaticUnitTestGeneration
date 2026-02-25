package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;
import java.util.Calendar;
import java.util.TimeZone;

public class andExpectReturnTimeEqualToTest {

    @Test
    public void testAndExpectReturnTimeEqualTo() {
        // Test with null value
        Criteria criteria = new AppointmentExample().andExpectReturnTimeEqualTo(null);
        assertNotNull(criteria);

        // Test with non-null value
        Date date = new Date();
        criteria = new AppointmentExample().andExpectReturnTimeEqualTo(date);
        assertNotNull(criteria);

        // Test with specific date value
        Date specificDate = new Date(2022, 1, 1);
        criteria = new AppointmentExample().andExpectReturnTimeEqualTo(specificDate);
        assertNotNull(criteria);

        // Test with different time zone
        TimeZone timeZone = TimeZone.getTimeZone("GMT+02:00");
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.set(2021, 0, 1, 0, 0, 0);
        Date differentTimeZoneDate = calendar.getTime();
        criteria = new AppointmentExample().andExpectReturnTimeEqualTo(differentTimeZoneDate);
        assertNotNull(criteria);

        // Test with future date
        Date futureDate = new Date(System.currentTimeMillis() + 1000000);
        criteria = new AppointmentExample().andExpectReturnTimeEqualTo(futureDate);
        assertNotNull(criteria);

        // Add additional assertions as needed
        // ...
    }
}
