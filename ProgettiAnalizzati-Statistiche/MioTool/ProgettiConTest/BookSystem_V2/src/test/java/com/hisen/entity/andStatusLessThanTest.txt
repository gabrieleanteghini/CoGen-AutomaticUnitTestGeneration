package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andStatusLessThanTest {

    @Test
    public void testAndStatusLessThan() {
        // Arrange
        AppointmentExample example = new AppointmentExample();
        Integer value = 10;
        
        // Act
        Criteria result = example.andStatusLessThan(value);
        
        // Assert
        assertNotNull(result);
        // Add more assertions if necessary
    }
}
