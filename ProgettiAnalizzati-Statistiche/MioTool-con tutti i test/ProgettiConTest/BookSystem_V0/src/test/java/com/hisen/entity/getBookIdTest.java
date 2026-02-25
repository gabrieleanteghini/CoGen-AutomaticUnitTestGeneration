package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import org.junit.Test;


public class getBookIdTest {

    @Test
    public void testGetBookId() {
        Book book = new Book();
        book.setBookId(1L);
        long expected = 1L;
        long actual = book.getBookId();
        assertEquals(expected, actual);
    }
}
