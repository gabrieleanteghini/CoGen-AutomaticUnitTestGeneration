package com.hisen.controller;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class detailTest {

    private BookController bookController;

    @Before
    void setUp() {
        bookController = new BookController();
    }

    @Test
    void testDetail() {
        Long bookId = 1L;
        Book book = bookController.detail(bookId);
        assertNotNull(book);
        assertEquals(bookId, book.getBookId());
    }

    @Test
    void testDetailWithInvalidBookId() {
        Long bookId = -1L;
        Book book = bookController.detail(bookId);
        assertNull(book);
    }

    @Test
    void testDetailWithNonExistentBook() {
        Long bookId = 100L;
        Book book = bookController.detail(bookId);
        assertNull(book);
    }
}
