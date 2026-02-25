package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andStatusNotInTest {

    @Test
    public void testAndStatusNotIn() {
        AppointmentExample example = new AppointmentExample();
        List<Integer> values = new ArrayList<>();
        values.add(1);
        values.add(2);
        values.add(3);

        Criteria criteria = example.andStatusNotIn(values);

        assertNotNull(criteria);
        // Assert other conditions here if necessary
    }

}
