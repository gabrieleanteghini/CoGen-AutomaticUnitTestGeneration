package com.hisen.web;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;
import com.hisen.service.BookService;

public class countNumTest {

    private BookController bookController;
    private BookService bookService;

    @Before
    void setUp() {
        bookService = mock(BookService.class);
        bookController = new BookController(bookService);
    }

    @Test
    void testCountNum() {
        // Arrange
        when(bookService.countNum()).thenReturn(0);

        // Act
        int result = bookController.countNum();

        // Assert
        assertEquals(0, result);
    }

    @Test
    void testCountNumWithNoBooks() {
        // Arrange
        when(bookService.countNum()).thenReturn(0);

        // Act
        int result = bookController.countNum();

        // Assert
        assertEquals(0, result);
    }

    @Test
    void testCountNumWithExactly10Books() {
        // Arrange
        when(bookService.countNum()).thenReturn(10);

        // Act
        int result = bookController.countNum();

        // Assert
        assertEquals(1, result);
    }

    @Test
    void testCountNumWith13Books() {
        // Arrange
        when(bookService.countNum()).thenReturn(13);

        // Act
        int result = bookController.countNum();

        // Assert
        assertEquals(2, result);
    }

    @Test
    void testCountNumWithMultipleOf10Books() {
        // Arrange
        when(bookService.countNum()).thenReturn(30);

        // Act
        int result = bookController.countNum();

        // Assert
        assertEquals(3, result);
    }

    @Test
    void testCountNumWithZeroRemainder() {
        // Arrange
        when(bookService.countNum()).thenReturn(20);

        // Act
        int result = bookController.countNum();

        // Assert
        assertEquals(2, result);
    }

    @Test
    void testCountNumWithNonZeroRemainder() {
        // Arrange
        when(bookService.countNum()).thenReturn(23);

        // Act
        int result = bookController.countNum();

        // Assert
        assertEquals(3, result);
    }
}
