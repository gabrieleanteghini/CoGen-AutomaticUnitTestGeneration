package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class isValidTest {
    
    private AppointmentExample appointmentExample;
    
    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }
    
    @Test
    public void isValid_ShouldReturnFalse_WhenCriteriaIsEmpty() {
        assertFalse(appointmentExample.isValid());
    }
    
    @Test
    public void isValid_ShouldReturnTrue_WhenCriteriaHasOneOrMoreElements() {
        // Add test data to criteria before running the test
        appointmentExample.criteria.add("Test Data");
        
        assertTrue(appointmentExample.isValid());
    }
    
    @Test
    public void isValid_ShouldReturnFalse_WhenCriteriaIsNull() {
        appointmentExample.criteria = null;
        
        assertFalse(appointmentExample.isValid());
    }
    
    @Test
    public void isValid_ShouldReturnFalse_WhenCriteriaIsEmptyAfterRemovingAllElements() {
        appointmentExample.criteria.add("Test Data");
        appointmentExample.criteria.remove("Test Data");
        
        assertFalse(appointmentExample.isValid());
    }
}
