package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andExpectReturnTimeLessThanTest {

    @Test
    public void testAndExpectReturnTimeLessThan() {
        // Arrange
        AppointmentExample example = new AppointmentExample();
        Date value = new Date();

        // Act
        Criteria result = example.andExpectReturnTimeLessThan(value);

        // Assert
        assertNotNull(result);
    }
  
    @Test
    public void testAndExpectReturnTimeLessThanWithNullValue() {
        // Arrange
        AppointmentExample example = new AppointmentExample();

        // Act
        Criteria result = example.andExpectReturnTimeLessThan(null);

        // Assert
        assertNotNull(result);
    }
  
    @Test
    public void testAndExpectReturnTimeLessThanWithValueEqualToCurrentDate() {
        // Arrange
        AppointmentExample example = new AppointmentExample();
        Date currentDate = new Date();

        // Act
        Criteria result = example.andExpectReturnTimeLessThan(currentDate);

        // Assert
        assertNotNull(result);
    }
  
    @Test
    public void testAndExpectReturnTimeLessThanWithValueGreaterThanCurrentDate() {
        // Arrange
        AppointmentExample example = new AppointmentExample();
        Date futureDate = new Date(System.currentTimeMillis() + 86400000); // Add 1 day in milliseconds

        // Act
        Criteria result = example.andExpectReturnTimeLessThan(futureDate);

        // Assert
        assertNotNull(result);
    }
  
public class andExpectReturnTimeLessThanTest {
        public Criteria andExpectReturnTimeLessThan(Date value) {
            addCriterion("expect_return_time <", value, "expectReturnTime");
            return (Criteria) this;
        }
    }
}
