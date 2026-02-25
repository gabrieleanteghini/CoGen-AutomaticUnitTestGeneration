package com.hisen.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class countNumTest {

  @Test
  public void testCountNum() {
    // your code
  }

  @Test
  public void testCountNumWithZeroBooks() {
    // Arrange
    BookService bookService = new BookServiceImpl();

    // Act
    int count = bookService.countNum();

    // Assert
    assertEquals(0, count, "Expected count is zero");
  }

  @Test
  public void testCountNumWithOneBook() {
    // Arrange
    BookService bookService = new BookServiceImpl();
    Book book = new Book();
    book.setId(1);
    book.setTitle("Test Book");
    book.setAuthor("Test Author");
    bookService.addBook(book);

    // Act
    int count = bookService.countNum();

    // Assert
    assertEquals(1, count, "Expected count is one");
  }

  @Test
  public void testCountNumWithMultipleBooks() {
    // Arrange
    BookService bookService = new BookServiceImpl();
    Book book1 = new Book();
    book1.setId(1);
    book1.setTitle("Test Book 1");
    book1.setAuthor("Test Author 1");
    bookService.addBook(book1);

    Book book2 = new Book();
    book2.setId(2);
    book2.setTitle("Test Book 2");
    book2.setAuthor("Test Author 2");
    bookService.addBook(book2);

    // Act
    int count = bookService.countNum();

    // Assert
    assertEquals(2, count, "Expected count is two");
  }
}
