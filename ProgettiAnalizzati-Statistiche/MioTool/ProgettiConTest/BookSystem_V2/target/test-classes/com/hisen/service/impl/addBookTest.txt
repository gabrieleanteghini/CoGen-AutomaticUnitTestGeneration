package com.hisen.service.impl;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.sql.Date;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class addBookTest {

    private BookServiceImpl bookService;

    @Before
    void setUp() {
        bookService = new BookServiceImpl();
    }

    @Test
    public void testAddBook() {
        Book book = new Book();

        int result = bookService.addBook(book);
        assertEquals(expectedResult, result);
    }

    @Test
    public void testAddBookWithNullBook() {
        int result = bookService.addBook(null);
        assertEquals(-1, result);
    }

    @Test
    public void testAddBookWithValidBook() {
        Book book = new Book();

        int result = bookService.addBook(book);
        assertTrue(result > 0);
    }
}
