package com.hisen.bean.entity;

// Import necessary packages and classes
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class andBookIdNotBetweenTest {
    
    // Test for andBookIdNotBetween method
    @Test
    public void testAndBookIdNotBetween() {
        AppointmentExample.Criteria criteria = new AppointmentExample().andBookIdNotBetween(1, 5);
        
        assertEquals("book_id not between", criteria.getCriterion());
        assertEquals(1, criteria.getValue1());
        assertEquals(5, criteria.getValue2());
        assertEquals("bookId", criteria.getField());
    }
}
