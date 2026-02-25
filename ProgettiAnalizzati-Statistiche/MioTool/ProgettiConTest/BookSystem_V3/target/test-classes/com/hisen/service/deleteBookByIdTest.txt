package com.hisen.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class deleteBookByIdTest {

    private BookService bookService;

    @Before
    public void setUp() {
        bookService = new BookServiceImpl(); // Assuming you have implemented the BookService interface
    }

    @Test
    public void testDeleteBookById() {
        long bookId = 12345L; // Replace with valid book id

        int result = bookService.deleteBookById(bookId);

        assertEquals(1, result);
    }
}
