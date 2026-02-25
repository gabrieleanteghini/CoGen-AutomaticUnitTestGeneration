package com.hisen.entity;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class toStringTest {
    
    private Book book;
    
    @Before
    public void setUp() {
        book = new Book();
        book.setBookId(123);
        book.setName("Test Book");
        book.setNumber(2);
        book.setDetail("This is a test");
    }
    
    @Test
    public void testToString() {
        String expected = "Book{bookId=123, name='Test Book', number=2, detail='This is a test'}";
        String actual = book.toString();
        assertEquals(expected, actual);
    }
    
}
