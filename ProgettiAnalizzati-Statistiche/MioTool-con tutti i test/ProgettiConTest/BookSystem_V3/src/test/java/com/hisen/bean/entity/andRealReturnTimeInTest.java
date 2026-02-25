package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class andRealReturnTimeInTest {
    private AppointmentExample appointmentExample;
    private Criteria criteria;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
        criteria = new Criteria();
    }

    @Test
    public void testAndRealReturnTimeIn() {
        List<Date> values = new ArrayList<>();
        values.add(new Date());
        values.add(new Date());

        Criteria result = appointmentExample.andRealReturnTimeIn(values);
        assertNotNull(result);
        assertSame(criteria, result);
        // Add any additional assertions specific to your test case
    }
}
