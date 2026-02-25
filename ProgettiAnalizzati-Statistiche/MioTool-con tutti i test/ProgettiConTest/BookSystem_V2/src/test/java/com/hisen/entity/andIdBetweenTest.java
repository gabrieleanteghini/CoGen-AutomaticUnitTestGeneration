package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andIdBetweenTest {

    @Test
    public void testAndIdBetween() {
        AppointmentExample example = new AppointmentExample();
        Criteria criteria = example.andIdBetween(1, 10);
        
        // assertions
        // add your assertions here
        // for example:
        // assertEquals(expected, actual);
    }
}
