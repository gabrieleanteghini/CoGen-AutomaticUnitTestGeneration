package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Collections;

public class andExpectReturnTimeNotInTest {

    private AppointmentExample appointmentExample;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testAndExpectReturnTimeNotIn() {
        List<Date> values = Arrays.asList(new Date(), new Date());
        Criteria result = appointmentExample.andExpectReturnTimeNotIn(values);
        assertNotNull(result);
    }

    @Test
    public void testAndExpectReturnTimeNotIn_EmptyInput() {
        List<Date> values = Collections.emptyList();
        Criteria result = appointmentExample.andExpectReturnTimeNotIn(values);
        assertNotNull(result);
    }

    @Test
    public void testAndExpectReturnTimeNotIn_NullInput() {
        Criteria result = appointmentExample.andExpectReturnTimeNotIn(null);
        assertNotNull(result);
    }

    @Test
    public void testAndExpectReturnTimeNotIn_DuplicateValues() {
        List<Date> values = Arrays.asList(new Date(), new Date(), new Date());
        Criteria result = appointmentExample.andExpectReturnTimeNotIn(values);
        assertNotNull(result);
    }

    @Test
    public void testAndExpectReturnTimeNotIn_ValidValues() {
        List<Date> values = Arrays.asList(new Date(), new Date());
        Criteria result = appointmentExample.andExpectReturnTimeNotIn(values);
        assertNotNull(result);
    }
}
