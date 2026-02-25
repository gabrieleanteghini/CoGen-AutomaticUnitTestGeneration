package com.hisen.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

@Execution(ExecutionMode.CONCURRENT)
public class deleteBookByIdTest {

    private BookServiceImpl bookService;

    @Before
    public void setUp() {
        bookService = new BookServiceImpl();
    }

    @Test
    public void testDeleteBookById() {
        long id = 1;
        int result = bookService.deleteBookById(id);
        assertEquals(1, result);
    }
    
    // Additional test cases to cover missing scenarios
    
    @Test
    public void testDeleteBookByIdNonExistingId() {
        long id = 100;
        int result = bookService.deleteBookById(id);
        assertEquals(0, result);
    }
    
    @Test
    public void testDeleteBookByIdMultipleBooks() {
        long id1 = 1;
        long id2 = 2;
        
        // Add book with id1
        Book book1 = new Book();
        book1.setId(id1);
        bookService.addBook(book1);
        
        // Add book with id2
        Book book2 = new Book();
        book2.setId(id2);
        bookService.addBook(book2);
        
        // Delete book with id1
        int result1 = bookService.deleteBookById(id1);
        assertEquals(1, result1);
        
        // Delete book with id2
        int result2 = bookService.deleteBookById(id2);
        assertEquals(1, result2);
    }
}
