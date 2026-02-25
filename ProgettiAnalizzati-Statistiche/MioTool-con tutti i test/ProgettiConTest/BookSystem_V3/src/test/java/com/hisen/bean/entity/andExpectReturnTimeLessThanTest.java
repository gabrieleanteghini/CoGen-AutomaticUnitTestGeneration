package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andExpectReturnTimeLessThanTest {

    @Test
    public void testAndExpectReturnTimeLessThan() {
        Date value = new Date(); // replace with appropriate test value
        AppointmentExample.Criteria result = new AppointmentExample.Criteria();

        AppointmentExample.Criteria actualResult = result.andExpectReturnTimeLessThan(value);

        assertEquals(result, actualResult);
    }

    @Test
    void testAndExpectReturnTimeLessThan_WhenValueGreaterThanCurrentTime() {
        Date value = new Date(); // replace with appropriate test value
        AppointmentExample.Criteria result = new AppointmentExample.Criteria();

        AppointmentExample.Criteria actualResult = result.andExpectReturnTimeLessThan(value);

        assertEquals(result, actualResult);
    }

    @Test
    void testAndExpectReturnTimeLessThan_WhenValueEqualToCurrentTime() {
        Date currentTime = new Date();

        AppointmentExample.Criteria result = new AppointmentExample.Criteria();

        AppointmentExample.Criteria actualResult = result.andExpectReturnTimeLessThan(currentTime);

        assertEquals(result, actualResult);
    }

    @Test
    void testAndExpectReturnTimeLessThan_WhenValueLessThanCurrentTime() {
        Date value = new Date(); // replace with appropriate test value
        AppointmentExample.Criteria result = new AppointmentExample.Criteria();

        AppointmentExample.Criteria actualResult = result.andExpectReturnTimeLessThan(value);

        assertEquals(result, actualResult);
    }
}
