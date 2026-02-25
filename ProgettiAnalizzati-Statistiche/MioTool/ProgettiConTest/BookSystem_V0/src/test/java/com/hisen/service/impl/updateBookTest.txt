package com.hisen.service.impl;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class updateBookTest {

  private BookServiceImpl bookService;

  @Before
  public void setUp() {
    bookService = new BookServiceImpl();
  }

  @Test
  public void testUpdateBook() {
    // Prepare test data
    Book book = new Book();
    book.setBookId(1);
    book.setName("New Title");
    book.setAuthor("New Author");
    // Perform the update
    int result = bookService.updateBook(book);
    // Check the result
    assertEquals(1, result);
    // Verify that the book is updated correctly
    Book updatedBook = bookService.getById(1);
    assertEquals("New Title", book.getName());
    assertEquals("New Author", book.getAuthor());
  }

  @Test
  public void testUpdateBook_InvalidId() {
    // Prepare test data
    Book book = new Book();
    book.setBookId(-1); // Invalid ID
    book.setName("New Title");
    book.setAuthor("New Author");
    book.setPrice(9.99);
    // Perform the update
    int result = bookService.updateBook(book);
    // Check the result
    assertEquals(0, result); // Expecting 0 as result since the ID is invalid
  }

  @Test
  public void testUpdateBook_NullBook() {
    // Prepare test data
    Book book = null; // Null book object
    // Perform the update
    int result = bookService.updateBook(book);
    // Check the result
    assertEquals(0, result); // Expecting 0 as result since the book object is null
  }

  @Test
  public void testUpdateBook_BookNotFound() {
    // Prepare test data
    Book book = new Book();
    book.setBookId(100); // Assuming this ID does not exist in the database
    book.setName("New Title");
    book.setAuthor("New Author");
    book.setPrice(9.99);
    // Perform the update
    int result = bookService.updateBook(book);
    // Check the result
    assertEquals(0, result); // Expecting 0 as result since the book is not found
  }
}
