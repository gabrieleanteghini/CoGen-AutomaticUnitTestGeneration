package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Arrays;
import java.util.List;

public class andBookIdNotInTest {

    @Test
    public void testAndBookIdNotIn() {
        AppointmentExample example = new AppointmentExample();
        List<Integer> values = Arrays.asList(1, 2, 3);
        
        Criteria criteria = example.andBookIdNotIn(values);
        
        assertNotNull(criteria);
        // Add additional assertions as needed
    }
}
