package com.hisen.web;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class deleteBookByIdTest {

    private BookController bookController;
    
    @Before
    public void setUp() {
        bookController = new BookController();
    }
    
    @Test
    public void testDeleteBookById() {
        Long bookId = 1L;
        String result = bookController.deleteBookById(bookId);
        assertEquals("success", result);
    }
    
    @Test
    public void testDeleteBookById_Success() {
        Long bookId = 1L;
        String result = bookController.deleteBookById(bookId);
        assertEquals("success", result);
    }
    
    @Test
    public void testDeleteBookById_NonExistingBook_ReturnsError(){
        Long bookId = 100L;
        String result = bookController.deleteBookById(bookId);
        assertEquals("error", result);
    }
    
    @Test
    public void testDeleteBookById_NullBookId_ReturnsError(){
        Long bookId = null;
        String result = bookController.deleteBookById(bookId);
        assertEquals("error", result);
    }
}
