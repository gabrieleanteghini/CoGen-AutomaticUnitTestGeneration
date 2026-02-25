package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andBookIdGreaterThanOrEqualToTest {

    @Test
    public void testAndBookIdGreaterThanOrEqualTo() {
        AppointmentExample example = new AppointmentExample();
        Criteria criteria = example.andBookIdGreaterThanOrEqualTo(10);
        
        assertNotNull(criteria);
        
        // Add assertions for the generated code
        
        // Example assertions
        assertEquals("book_id >=", criteria.getCondition());
        assertEquals(10, criteria.getValue());
        assertEquals("bookId", criteria.getProperty());
    }

}
