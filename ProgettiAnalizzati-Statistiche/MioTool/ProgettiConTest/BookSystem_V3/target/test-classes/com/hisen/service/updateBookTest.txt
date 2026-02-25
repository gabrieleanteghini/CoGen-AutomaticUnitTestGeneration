package com.hisen.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class updateBookTest {

    private BookService bookService;

    @Before
    public void setUp() {
        bookService = new BookServiceImpl();
    }

    @Test
    public void testUpdateBook() {
        // Create a new book
        Book book = new Book();
        book.setId(1);
        book.setTitle("New Title");
        book.setAuthor("New Author");
        book.setPublisher("New Publisher");

        // Update the book
        int result = bookService.updateBook(book);

        // Assert that the update was successful
        assertEquals(1, result);
    }
}
