package com.hisen.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class deleteBookByIdTest {
    private BookService bookService;
    
    @BeforeEach
    void setUp() {
        bookService = new BookServiceImpl();
    }
    
    @Test
    void testDeleteBookById() {
        // Test case 1: Valid id
        long validId = 123;
        int result1 = bookService.deleteBookById(validId);
        assertEquals(1, result1);
        
        // Test case 2: Invalid id
        long invalidId = -1;
        int result2 = bookService.deleteBookById(invalidId);
        assertEquals(0, result2);
        
        // Test case 3: Non-existing id
        long nonExistingId = 999;
        int result3 = bookService.deleteBookById(nonExistingId);
        assertEquals(0, result3);
    }
}
