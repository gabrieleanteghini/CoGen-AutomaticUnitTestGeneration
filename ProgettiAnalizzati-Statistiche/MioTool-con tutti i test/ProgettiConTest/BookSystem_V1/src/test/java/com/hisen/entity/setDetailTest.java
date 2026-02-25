package com.hisen.entity;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class setDetailTest {

    private Book book;

    @Before
    public void setUp() {
        book = new Book();
        book.setDetail("old detail");
    }

    @Test
    public void testSetDetail() {
        // Before calling the method
        assertEquals("old detail", book.getDetail());

        // Calling the method
        book.setDetail("new detail");

        // After calling the method
        assertEquals("new detail", book.getDetail());
    }
}
