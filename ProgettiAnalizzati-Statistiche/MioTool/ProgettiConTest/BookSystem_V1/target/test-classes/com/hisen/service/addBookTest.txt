package com.hisen.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;
import com.hisen.service.impl.BookServiceImpl;
public class addBookTest {
  
  private BookService bookService;
  
  @Before
  void setUp() {
    // Initialize the BookService object
    bookService = new BookServiceImpl();
  }
  
  @Test
  public void testAddBook() {
    // Create a new Book object for testing
    Book book = new Book();
    book.setBookId(1);
    book.setName("Test Book");
    
    // Add the book
    int result = bookService.addBook(book);
    
    // Assert that the book was added successfully
    assertEquals(1, result);
    
    // Retrieve the book from the database
    Book addedBook = bookService.getById(1);
    
    // Assert that the retrieved book matches the added book
    assertEquals(book.getBookId(), addedBook.getBookId());
    assertEquals(book.getName(), addedBook.getName());
  }
  
  @After
  public void tearDown() {
    // Cleanup the database after each test
    bookService.deleteBookById(1);
  }
}
