package com.hisen.entity;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class getNumberTest {

    private Book book;

    @Before
    public void setUp() {
        book = new Book();
        book.setNumber(10);
    }

    @Test
    public void testGetNumber() {
        int expected = 10;
        int actual = book.getNumber();
        assertEquals(expected, actual);
    }
}
