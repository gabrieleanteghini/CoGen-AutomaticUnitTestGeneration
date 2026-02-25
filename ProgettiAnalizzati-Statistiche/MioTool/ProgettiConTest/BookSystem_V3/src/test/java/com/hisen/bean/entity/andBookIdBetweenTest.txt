package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andBookIdBetweenTest {

    @Test
    public void testAndBookIdBetween() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        Integer value1 = 1;
        Integer value2 = 2;

        AppointmentExample.Criteria result = criteria.andBookIdBetween(value1, value2);

        assertNotNull(result);
        assertEquals("book_id between", criteria.getCriterion());
        assertEquals(value1, criteria.getValue1());
        assertEquals(value2, criteria.getValue2());
        assertEquals("bookId", criteria.getProperty());
    }
}
