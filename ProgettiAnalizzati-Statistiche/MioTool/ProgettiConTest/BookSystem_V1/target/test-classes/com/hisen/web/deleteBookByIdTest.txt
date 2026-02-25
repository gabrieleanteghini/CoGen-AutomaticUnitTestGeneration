package com.hisen.web;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class deleteBookByIdTest {
    
    private BookController bookController;

    @Before
    public void setUp() {
        bookController = new BookController();
    }

    @Test
    public void testDeleteBookById() {
        // Arrange
        Long bookId = 1L;

        // Act
        String result = bookController.deleteBookById(bookId);

        // Assert
        assertEquals("success", result);
    }

    @Test
    public void testDeleteBookById_NotFound() {
        // Arrange
        Long bookId = 999L;

        // Act
        String result = bookController.deleteBookById(bookId);

        // Assert
        assertEquals("error", result);
    }

    @Test
    public void testDeleteBookById_NullId() {
        // Arrange
        Long bookId = null;

        // Act
        String result = bookController.deleteBookById(bookId);

        // Assert
        assertEquals("error", result);
    }
}
