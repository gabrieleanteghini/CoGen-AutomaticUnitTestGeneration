package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class orTest {

    @Test
    public void testOr() {
        // Create an instance of AppointmentExample
        AppointmentExample example = new AppointmentExample();

        // Call the or() method
        Criteria criteria = example.or();

        // Check if the returned Criteria object is not null
        assertNotNull(criteria);

        // You can add more assertions here to further verify the behavior of the or() method
        // For example:
        // - Assert that the returned Criteria object is added to the oredCriteria list
        // - Assert specific properties or states of the returned Criteria object

        // ...
    }
}
