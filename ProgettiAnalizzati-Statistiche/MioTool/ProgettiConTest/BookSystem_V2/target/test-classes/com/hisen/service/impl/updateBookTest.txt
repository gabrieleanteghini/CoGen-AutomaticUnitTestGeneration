package com.hisen.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class updateBookTest {

  private BookService bookService;

  @Before
  public void setUp() {
    bookService = new BookServiceImpl();
  }

  @Test
  public void testUpdateBook() {
    // Arrange
    Book book = new Book();
    book.setId(1);
    book.setTitle("New Title");

    // Act
    int result = bookService.updateBook(book);

    // Assert
    assertEquals(1, result);
  }
  
  // Test case 1: Updating an existing book with a different title
  @Test
  public void testUpdateBookWithDifferentTitle() {
    // Arrange
    Book book = new Book();
    book.setId(1);
    book.setTitle("Different Title");

    // Act
    int result = bookService.updateBook(book);

    // Assert
    assertEquals(1, result);
  }

  // Test case 2: Updating a non-existing book
  @Test
  public void testUpdateNonExistingBook() {
    // Arrange
    Book book = new Book();
    book.setId(100); // Assuming book with ID 100 does not exist
    book.setTitle("New Title");

    // Act
    int result = bookService.updateBook(book);

    // Assert
    assertEquals(0, result);
  }

  // Test case 3: Updating a book with a null title
  @Test
  public void testUpdateBookWithNullTitle() {
    // Arrange
    Book book = new Book();
    book.setId(1);
    book.setTitle(null);

    // Act
    int result = bookService.updateBook(book);

    // Assert
    assertEquals(0, result);
  }

  // Test case 4: Updating a book with an empty title
  @Test
  public void testUpdateBookWithEmptyTitle() {
    // Arrange
    Book book = new Book();
    book.setId(1);
    book.setTitle("");

    // Act
    int result = bookService.updateBook(book);

    // Assert
    assertEquals(0, result);
  }
}
