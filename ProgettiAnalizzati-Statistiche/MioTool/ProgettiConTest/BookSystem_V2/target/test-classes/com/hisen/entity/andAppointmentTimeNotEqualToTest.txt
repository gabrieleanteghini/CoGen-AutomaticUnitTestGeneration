package com.hisen.entity;

// your code
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andAppointmentTimeNotEqualToTest {

    @Test
    public void testAndAppointmentTimeNotEqualTo() {
        // Create an instance of AppointmentExample
        AppointmentExample example = new AppointmentExample();

        // Set up the input Date value
        Date value = new Date();

        // Call the method under test
        Criteria result = example.andAppointmentTimeNotEqualTo(value);

        // Assert the returned value is of type Criteria
        assertInstanceOf(Criteria.class, result);

        // Perform any additional assertions on the result if necessary
        // ...

        // Add more test cases if needed
        // ...
    }
}
