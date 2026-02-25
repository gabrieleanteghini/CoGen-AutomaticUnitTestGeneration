package com.hisen.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import com.hisen.dao.BookDao;
import com.hisen.bean.entity.Book;
import org.junit.jupiter.api.Before;
import org.junit.jupiter.api.Test;

public class addBookTest {

  private BookDao bookDao;
  private BookServiceImpl bookService;

  @Before
  void setUp() {
    bookDao = mock(BookDao.class);
    bookService = new BookServiceImpl(bookDao);
  }

  @Test
  void addBook_shouldReturnOne() {
    // Arrange
    Book book = new Book("Title", "Author");
    when(bookDao.addBook(book)).thenReturn(1);

    // Act
    int result = bookService.addBook(book);

    // Assert
    assertEquals(1, result);
    verify(bookDao).addBook(book);
  }

  @Test
  void addBook_shouldReturnZero() {
    // Arrange
    Book book = new Book("Title", "Author");
    when(bookDao.addBook(book)).thenReturn(0);

    // Act
    int result = bookService.addBook(book);

    // Assert
    assertEquals(0, result);
    verify(bookDao).addBook(book);
  }
}
