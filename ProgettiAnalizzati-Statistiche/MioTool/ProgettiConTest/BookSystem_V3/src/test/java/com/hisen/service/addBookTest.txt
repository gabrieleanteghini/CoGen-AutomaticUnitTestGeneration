package com.hisen.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class addBookTest {

    private BookService bookService;

    @Before
    public void setUp() {
        bookService = new BookServiceImpl();
    }

    @Test
    public void testAddBook() {
        // Create a new book
        Book book = new Book();
        book.setId(1);
        book.setTitle("Book Title");
        book.setAuthor("Book Author");

        // Add the book
        int result = bookService.addBook(book);

        // Verify the result
        assertEquals(1, result);
    }

}
