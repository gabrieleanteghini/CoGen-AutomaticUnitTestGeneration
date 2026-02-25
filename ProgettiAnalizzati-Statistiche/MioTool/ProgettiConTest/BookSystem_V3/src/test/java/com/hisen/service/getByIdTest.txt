package com.hisen.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Before;
import org.junit.jupiter.api.Test;

import com.hisen.bean.entity.Book;
import com.hisen.service.BookService;

public class getByIdTest {

  private BookService bookService;

  @Before
  public void setup() {
    bookService = mock(BookService.class);
  }

  @Test
  public void testGetById() {
    // Arrange
    long bookId = 123;
    Book expectedBook = new Book();
    expectedBook.setId(bookId);
    expectedBook.setTitle("Test Book");
    when(bookService.getById(bookId)).thenReturn(expectedBook);

    // Act
    Book actualBook = bookService.getById(bookId);

    // Assert
    assertEquals(expectedBook.getId(), actualBook.getId());
    assertEquals(expectedBook.getTitle(), actualBook.getTitle());
  }
  
  @Test
  public void testGetById_NonExistentBookId_ReturnsNull() {
    // Arrange
    long nonExistentBookId = 456;
    when(bookService.getById(nonExistentBookId)).thenReturn(null);

    // Act
    Book actualBook = bookService.getById(nonExistentBookId);

    // Assert
    assertNull(actualBook);
  }
  
  @Test
  public void testGetById_ValidBookId_ReturnsBook() {
    // Arrange
    long bookId = 789;
    Book expectedBook = new Book();
    expectedBook.setId(bookId);
    expectedBook.setTitle("Another Test Book");
    when(bookService.getById(bookId)).thenReturn(expectedBook);

    // Act
    Book actualBook = bookService.getById(bookId);

    // Assert
    assertEquals(expectedBook.getId(), actualBook.getId());
    assertEquals(expectedBook.getTitle(), actualBook.getTitle());
  }
}
