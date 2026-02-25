package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andBookIdLessThanOrEqualToTest {
    
    @Test
    public void testAndBookIdLessThanOrEqualTo() {
        AppointmentExample example = new AppointmentExample();
        Integer value = 10;
        Criteria criteria = example.andBookIdLessThanOrEqualTo(value);
        
        // Assertion statements
        assertNotNull(criteria);
        assertEquals(value, criteria.getValue());
        assertEquals("book_id <=", criteria.getCondition());
        assertEquals("bookId", criteria.getProperty());
    }
}
