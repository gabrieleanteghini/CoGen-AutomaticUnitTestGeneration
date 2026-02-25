package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class andBookIdInTest {

    @Test
    public void testAndBookIdIn() {
        AppointmentExample example = new AppointmentExample();
        List<Integer> values = Arrays.asList(1, 2, 3);
        Criteria criteria = example.andBookIdIn(values);

        assertEquals("book_id in", criteria.getCondition());
        assertSame(values, criteria.getValues());
        assertEquals("bookId", criteria.getProperty());
        assertSame(example, criteria);
    }
}
