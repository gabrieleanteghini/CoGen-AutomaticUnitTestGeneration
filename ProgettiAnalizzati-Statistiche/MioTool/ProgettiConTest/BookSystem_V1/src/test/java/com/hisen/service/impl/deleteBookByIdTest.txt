package com.hisen.service.impl;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class deleteBookByIdTest {

    private BookServiceImpl bookService;

    @Before
    public void setup() {
        bookService = new BookServiceImpl();
    }

    @Test
    public void testDeleteBookById() {
        long id = 1;
        int result = bookService.deleteBookById(id);
        assertEquals(1, result);
    }

    @Test
    public void testDeleteBookById_NonexistentId() {
        long id = 100;
        int result = bookService.deleteBookById(id);
        assertEquals(0, result);
    }

    @Test
    public void testDeleteBookById_NegativeId() {
        long id = -1;
        int result = bookService.deleteBookById(id);
        assertEquals(0, result);
    }
}
