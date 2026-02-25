package com.hisen.entity;

// Import necessary packages
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

// Test class for UserExample
public class andUserPhoneGreaterThanOrEqualToTest {

    // Test for andUserPhoneGreaterThanOrEqualTo method
    @Test
    void testAndUserPhoneGreaterThanOrEqualTo() {
        // Create instance of UserExample class
        UserExample userExample = new UserExample();

        // Test input values
        String value = "1234";

        // Perform the method invocation
        Criteria result = userExample.andUserPhoneGreaterThanOrEqualTo(value);

        // Validation
        assertNotNull(result);
        // Additional assertions can be added here based on the expected behavior
    }
}
