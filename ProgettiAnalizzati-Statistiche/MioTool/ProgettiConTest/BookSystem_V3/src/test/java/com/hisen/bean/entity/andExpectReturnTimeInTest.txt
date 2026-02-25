package com.hisen.bean.entity;

// import statements
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class andExpectReturnTimeInTest {

    @Test
    public void testAndExpectReturnTimeIn() {
        // Setup
        AppointmentExample example = new AppointmentExample();
        List<Date> values = Arrays.asList(new Date(), new Date());

        // Exercise
        Criteria result = example.andExpectReturnTimeIn(values);

        // Verify
        assertNotNull(result);
        // Additional assertions if necessary
    }

    @Test
    public void testAndExpectReturnTimeInWithEmptyList() {
        // Setup
        AppointmentExample example = new AppointmentExample();
        List<Date> values = Arrays.asList();

        // Exercise
        Criteria result = example.andExpectReturnTimeIn(values);

        // Verify
        assertNotNull(result);
        // Additional assertions if necessary
    }

    @Test
    public void testAndExpectReturnTimeInWithNullList() {
        // Setup
        AppointmentExample example = new AppointmentExample();
        List<Date> values = null;

        // Exercise
        Criteria result = example.andExpectReturnTimeIn(values);

        // Verify
        assertNotNull(result);
        // Additional assertions if necessary
    }

    // Generated class
public class andExpectReturnTimeInTest {
        // Provide the definition of Criteria if necessary
    }
}
