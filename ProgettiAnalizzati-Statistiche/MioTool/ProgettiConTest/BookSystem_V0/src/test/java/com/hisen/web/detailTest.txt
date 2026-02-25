package com.hisen.web;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Before;
import org.junit.Test;
import org.springframework.ui.Model;

import com.hisen.entity.Book;

public class detailTest {
    
    private BookController bookController;
    
    @Before
    void setUp() {
        bookController = new BookController();
    }
    
    @Test
    void TestDetail() {
        // Arrange
        Long bookId = 1L;
        Model model = new Model();
        
        // Act
        String result = bookController.detail(bookId, model);
        
        // Assert
        assertEquals("detail", result);
        assertEquals(bookId, model.getAttribute("book").getBookId());
    }
    
}
