package com.hisen.controller;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class addTest {

    private BookController bookController;
    
    @Before
    void setUp() {
        bookController = new BookController();
    }

    @Test
    void testAdd() {
        // Arrange
        Book book = new Book();
        
        // Act
        int result = bookController.add(book);
        
        // Assert
        assertEquals(-2, result);
    }
    
    @Test
    void testAddBookWithExistingId() {
        // Arrange
        Book book = new Book();
        book.setBookId(1L); // Assuming book with ID 1 already exists
        
        // Act
        int result = bookController.add(book);
        
        // Assert
        assertEquals(-2, result);
    }
    
    @Test
    void testAddBookWithNonExistingId() {
        // Arrange
        Book book = new Book();
        book.setBookId(2L); // Assuming book with ID 2 does not exist
        
        // Act
        int result = bookController.add(book);
        
        // Assert
        assertEquals(0, result);
    }
    
    @Test
    void testAddNullBook() {
        // Arrange
        Book book = null;
        
        // Act
        int result = bookController.add(book);
        
        // Assert
        assertEquals(-2, result);
    }
}
