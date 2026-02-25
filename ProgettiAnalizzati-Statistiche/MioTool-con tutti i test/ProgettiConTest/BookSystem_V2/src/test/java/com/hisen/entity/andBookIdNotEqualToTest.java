package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andBookIdNotEqualToTest {

    @Test
    public void testAndBookIdNotEqualTo() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        Integer value = 1;
        criteria.andBookIdNotEqualTo(value);
        assertEquals("book_id <>", criteria.getCriterion());
        assertEquals(value, criteria.getValue());
        assertEquals("bookId", criteria.getProperty());
    }
}
