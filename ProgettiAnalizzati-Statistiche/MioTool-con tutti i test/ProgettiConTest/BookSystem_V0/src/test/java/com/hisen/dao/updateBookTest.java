package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class updateBookTest {
    
    private BookDao bookDao;
    
    // Setup method to initialize the bookDao instance
    @BeforeEach
    void setup() {
        bookDao = new BookDaoImpl(); // Replace with the actual implementation of BookDao
    }
    
    @Test
    void testUpdateBook() {
        // Create a book to update with some test values
        Book bookToUpdate = new Book();
        bookToUpdate.setId(1); // Replace with the actual ID of the book to update
        bookToUpdate.setTitle("New Title"); // Replace with the updated title
        bookToUpdate.setAuthor("New Author"); // Replace with the updated author
        
        int result = bookDao.updateBook(bookToUpdate);
        
        // Check that the update was successful
        assertEquals(1, result);
        
        // Retrieve the updated book from the database
        Book updatedBook = bookDao.queryById(bookToUpdate.getId());
        
        // Check that the book fields have been updated correctly
        assertEquals(bookToUpdate.getTitle(), updatedBook.getTitle());
        assertEquals(bookToUpdate.getAuthor(), updatedBook.getAuthor());
    }
}
