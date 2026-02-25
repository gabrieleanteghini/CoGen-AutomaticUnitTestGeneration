package com.hisen.dao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class addBookTest {

    private BookDao bookDao;

    @Before
    public void setUp() {
        // Initialize bookDao object before each test
        bookDao = new BookDao();
    }

    @Test
    public void testAddBook() {
        // Create a new book object
        Book book = new Book();
        // Set the necessary book properties
        book.setId(1);
        // ...

        // Call the method to add the book to the database
        int result = bookDao.addBook(book);

        // Assert that the method returns the expected value
        assertEquals(1, result);
    }
}
