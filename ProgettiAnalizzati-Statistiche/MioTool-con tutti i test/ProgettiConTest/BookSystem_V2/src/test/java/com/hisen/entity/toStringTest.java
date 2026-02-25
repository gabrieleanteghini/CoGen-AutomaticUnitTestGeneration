package com.hisen.entity;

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

public class toStringTest {

    private Book book;

    @Before
    public void setUp() {
        book = new Book();
        book.setBookId(1);
        book.setName("Java Programming");
        book.setNumber(5);
        book.setDetail("A beginner's guide to Java programming.");
    }

    @Test
    public void testToString() {
        String expected = "Book{bookId=1, name='Java Programming', number=5, detail='A beginner's guide to Java programming.'}";
        String actual = book.toString();
        assertEquals(expected, actual);
    }
}
