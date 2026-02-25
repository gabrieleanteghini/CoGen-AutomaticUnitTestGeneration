package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNumberIsNotNullTest {

    @Test
    public void testAndUserNumberIsNotNull() {
        AppointmentExample example = new AppointmentExample();
        Criteria criteria = example.andUserNumberIsNotNull();
        
        // Perform assertions here
        
    }
}
