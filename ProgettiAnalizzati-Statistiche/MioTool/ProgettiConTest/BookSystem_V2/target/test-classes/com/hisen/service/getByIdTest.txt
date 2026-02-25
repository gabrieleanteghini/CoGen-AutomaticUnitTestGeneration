package com.hisen.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getByIdTest {

  private BookService bookService;

  @Before
  void setUp() {
    bookService = new BookServiceImpl(); // or obtain an instance of the BookService implementation
  }

  @Test
  void testGetById() {
    // Arrange
    long bookId = 10;
    Book expectedBook = new Book(); // create the expected Book object

    // Act
    Book actualBook = bookService.getById(bookId);

    // Assert
    assertEquals(expectedBook, actualBook);
  }

  @Test
  void testGetByIdForNonExistingBook() {
    // Arrange
    long bookId = 20;

    // Act
    Book actualBook = bookService.getById(bookId);

    // Assert
    assertNull(actualBook);
  }

  @Test
  void testGetByIdForNegativeBookId() {
    // Arrange
    long bookId = -10;

    // Act
    Book actualBook = bookService.getById(bookId);

    // Assert
    assertNull(actualBook);
  }

  @Test
  void testGetByIdForZeroBookId() {
    // Arrange
    long bookId = 0;

    // Act
    Book actualBook = bookService.getById(bookId);

    // Assert
    assertNull(actualBook);
  }
}
