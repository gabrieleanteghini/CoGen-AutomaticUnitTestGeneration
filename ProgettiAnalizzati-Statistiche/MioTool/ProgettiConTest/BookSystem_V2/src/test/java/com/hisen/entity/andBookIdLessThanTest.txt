package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andBookIdLessThanTest {

    @Test
    public void testAndBookIdLessThan() {
        AppointmentExample example = new AppointmentExample();
        Criteria criteria = example.andBookIdLessThan(10);
        assertNotNull(criteria);
        assertEquals("book_id <", criteria.getCriterion());
        assertEquals(10, criteria.getValue());
        assertEquals("bookId", criteria.getField());
    }
}
