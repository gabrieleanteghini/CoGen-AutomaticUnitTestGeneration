package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNameBetweenTest {
    
    @Test
    public void testAndUserNameBetween() {
        // Prepare input
        String value1 = "value1";
        String value2 = "value2";

        // Execute method
        Criteria result = new UserExample().andUserNameBetween(value1, value2);

        // Verify output
        assertNotNull(result);
        // Add additional assertions as needed
    }
}
