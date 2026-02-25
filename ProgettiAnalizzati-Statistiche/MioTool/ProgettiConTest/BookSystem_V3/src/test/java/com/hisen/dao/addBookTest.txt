package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class addBookTest {

    private BookDao bookDao = new BookDaoImpl(); // Replace with the actual implementation class

    @Test
    public void testAddBook() {
        // Create a new Book object
        Book book = new Book();
        book.setId(1L);
        book.setTitle("Sample Title");
        book.setAuthor("Sample Author");

        // Add the book to the database
        int result = bookDao.addBook(book);

        // Assert that the book was successfully added
        assertEquals(1, result);
    }

    @Test
    public void testAddBook_SameBookTwice() {
        // Create a new Book object
        Book book = new Book();
        book.setId(2L);
        book.setTitle("Sample Title");
        book.setAuthor("Sample Author");

        // Add the book to the database twice
        int result1 = bookDao.addBook(book);
        int result2 = bookDao.addBook(book);

        // Assert that the book was added successfully the first time
        assertEquals(1, result1);

        // Assert that the book was not added the second time
        assertEquals(0, result2);
    }

    @Test
    public void testAddBook_NullBook() {
        // Add null book to the database
        int result = bookDao.addBook(null);

        // Assert that the book was not added
        assertEquals(0, result);
    }

    // Add more test methods here if needed

}
