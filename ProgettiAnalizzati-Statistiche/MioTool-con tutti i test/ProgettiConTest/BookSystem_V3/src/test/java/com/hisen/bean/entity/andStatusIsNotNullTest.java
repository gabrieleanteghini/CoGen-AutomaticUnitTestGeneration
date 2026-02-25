package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andStatusIsNotNullTest {

    private AppointmentExample example;

    @Before
    public void setUp() {
        example = new AppointmentExample();
    }

    @Test
    public void testAndStatusIsNotNull() {
        Criteria criteria = example.andStatusIsNotNull();
        // Add assertions here
    }

}
