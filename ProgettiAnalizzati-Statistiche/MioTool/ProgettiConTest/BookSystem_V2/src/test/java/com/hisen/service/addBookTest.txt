package com.hisen.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class addBookTest {

    private BookService bookService;

    @Before
    void setUp() {
        bookService = new BookServiceImpl();
    }

    @Test
    void testAddBook() {
        Book book = new Book();
        book.setId(1);
        book.setTitle("Test Book");
        book.setAuthor("Test Author");

        int result = bookService.addBook(book);
        assertEquals(1, result);

        Book addedBook = bookService.getById(1);
        assertNotNull(addedBook);

        assertEquals(book.getId(), addedBook.getId());
        assertEquals(book.getTitle(), addedBook.getTitle());
        assertEquals(book.getAuthor(), addedBook.getAuthor());
    }

    @Test
    void testAddBookWithNullObject() {
        int result = bookService.addBook(null);
        assertEquals(0, result);
    }

    @Test
    void testAddBookWithExistingId() {
        Book book = new Book();
        book.setId(1);
        book.setTitle("Test Book");
        book.setAuthor("Test Author");

        int result = bookService.addBook(book);
        assertEquals(0, result);
    }
}
