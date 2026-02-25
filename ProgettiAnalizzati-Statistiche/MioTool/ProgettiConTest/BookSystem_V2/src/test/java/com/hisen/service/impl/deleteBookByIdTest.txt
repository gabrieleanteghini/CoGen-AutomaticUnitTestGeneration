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

public class deleteBookByIdTest {
    
    private BookServiceImpl bookService;
    
    @Before
    public void setUp() {
        bookService = new BookServiceImpl();
    }
    
    @Test
    public void testDeleteBookById() {
        long id = 1L;
        int result = bookService.deleteBookById(id);
        assertEquals(1, result);
    }
    
    @Test
    public void testDeleteBookByIdWhenBookExists() {
        long id = 1L;
        int result = bookService.deleteBookById(id);
        assertEquals(1, result);
    }
    
    @Test
    public void testDeleteBookByIdWhenBookDoesNotExist() {
        long id = 100L;
        int result = bookService.deleteBookById(id);
        assertEquals(0, result);
    }
}
