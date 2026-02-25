package com.hisen.entity;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;
public class setBookIdTest {

    // JUnit test for setBookId() method
    @Test
    public void testSetBookId() {
        // Create a new Book object
        Book book = new Book();
        
        // Set the bookId value using the setBookId() method
        long expectedBookId = 12345L;
        book.setBookId(expectedBookId);
        
        // Verify that the bookId value is set correctly
        long actualBookId = book.getBookId();
        assertEquals(expectedBookId, actualBookId);
    }
}