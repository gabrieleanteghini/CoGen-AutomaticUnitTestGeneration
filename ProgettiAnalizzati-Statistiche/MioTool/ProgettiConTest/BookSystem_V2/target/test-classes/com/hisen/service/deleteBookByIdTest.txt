package com.hisen.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class deleteBookByIdTest {
  
  private BookService bookService;
  
  @Before
  public void setUp() {
    // Initialize bookService before each test
    bookService = new BookServiceImpl();
  }
  
  @Test
  public void testDeleteBookById() {
    // Test case 1: deleting a book that exists
    long existingBookId = 1;
    int result = bookService.deleteBookById(existingBookId);
    assertEquals(1, result);
    
    // Test case 2: deleting a book that does not exist
    long nonExistingBookId = 100;
    int result = bookService.deleteBookById(nonExistingBookId);
    assertEquals(0, result);
  }
}
