package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class setNumberTest {

    private Book book;

    @Before
    public void setUp() {
        book = new Book();
    }

    @Test
    public void testSetNumber() {
        // Test with positive number
        int number = 10;
        book.setNumber(number);
        assertEquals(number, book.getNumber());

        // Test with negative number
        number = -5;
        book.setNumber(number);
        assertEquals(number, book.getNumber());

        // Test with zero
        number = 0;
        book.setNumber(number);
        assertEquals(number, book.getNumber());
    }
}
