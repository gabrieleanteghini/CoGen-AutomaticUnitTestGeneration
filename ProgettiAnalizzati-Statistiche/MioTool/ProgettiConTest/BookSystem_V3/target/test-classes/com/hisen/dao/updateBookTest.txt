package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class updateBookTest {
    private BookDao bookDao;

    @Before
    void setUp() {
        bookDao = new BookDaoImpl(); // Replace BookDaoImpl with an actual implementation of BookDao
    }

    @Test
    void testUpdateBook() {
        // Create a new book
        Book book = new Book();
        book.setId(1); // Replace with the actual book ID
        book.setTitle("New Book Title");
        book.setAuthor("New Book Author");

        // Update the book
        int result = bookDao.updateBook(book);

        // Verify the result
        assertEquals(1, result);
    }
}
