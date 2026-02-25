package com.hisen.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class countNumTest {

  private BookService bookService;

  @Before
  void setUp() {
    // Initialize the BookService object
    bookService = new BookServiceImpl();
  }

  @Test
  void testCountNum() {
    // Test the countNum method by checking the return value
    int count = bookService.countNum();
    assertEquals(0, count, "Count should be 0 initially");
  }

  @Test
  void testCountNumWithAddedBook() {
    // Add a book to the service
    Book book = new Book();
    book.setId(1L);
    book.setTitle("Test Book");
    book.setAuthor("Test Author");
    int result = bookService.addBook(book);

    // Check if the countNum method returns 1
    int count = bookService.countNum();
    assertEquals(1, count, "Count should be 1 after adding a book");

    // Clean up by deleting the added book
    bookService.deleteBookById(1L);
  }

  @Test
  void testCountNumWithDeletedBook() {
    // Add a book to the service
    Book book = new Book();
    book.setId(1L);
    book.setTitle("Test Book");
    book.setAuthor("Test Author");
    bookService.addBook(book);

    // Delete the book
    int result = bookService.deleteBookById(1L);

    // Check if the countNum method returns 0
    int count = bookService.countNum();
    assertEquals(0, count, "Count should be 0 after deleting the book");
  }
}
