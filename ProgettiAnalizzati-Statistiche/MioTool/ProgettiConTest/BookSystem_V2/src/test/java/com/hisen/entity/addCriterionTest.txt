package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class addCriterionTest {

    @Test
    public void testAddCriterion() {
        AppointmentExample example = new AppointmentExample();

        try {
            example.addCriterion("condition", "value1", "value2", "property");
            fail("Expected RuntimeException was not thrown");
        } catch (RuntimeException e) {
            assertEquals("Between values for property cannot be null", e.getMessage());
        }
    }
}
