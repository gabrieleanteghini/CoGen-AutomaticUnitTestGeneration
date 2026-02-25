package com.hisen.service.impl;

import com.hisen.dao.BookDao;
import com.hisen.entity.Book;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class getByIdTest {

  private BookDao bookDao;
  private BookServiceImpl bookService;

  @BeforeEach
  void setUp() {
    bookDao = mock(BookDao.class);
    bookService = new BookServiceImpl();
    bookService.setBookDao(bookDao);
  }

  @Test
  void testGetById() {
    // Arrange
    long bookId = 1L;
    Book expectedBook = new Book();
    when(bookDao.queryById(bookId)).thenReturn(expectedBook);

    // Act
    Book actualBook = bookService.getById(bookId);

    // Assert
    assertSame(expectedBook, actualBook);
  }
}
