package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class setBookIdTest {

    private Book book;

    @Before
    public void setUp() {
        book = new Book();
    }

    @Test
    public void testSetBookId() {
        long bookId = 12345;
        book.setBookId(bookId);
        assertEquals(bookId, book.getBookId());
    }
}
