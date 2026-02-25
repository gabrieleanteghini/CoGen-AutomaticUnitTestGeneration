package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Arrays;
import java.util.List;
import com.hisen.bean.entity.AppointmentExample.Criteria;

public class andUserNumberInTest {

    private AppointmentExample appointmentExample;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testAndUserNumberIn() {
        List<Integer> values = Arrays.asList(1, 2, 3);
        Criteria result = appointmentExample.andUserNumberIn(values);
        assertNotNull(result);
    }
}
