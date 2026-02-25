package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.After;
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
        long expected = 12345;
        book.setBookId(expected);
        long actual = book.getBookId();
        assertEquals(expected, actual);
    }
}
