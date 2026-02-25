package com.hisen.service.impl;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class getByIdTest {

  @Mock
  private BookDao bookDao;
  
  @InjectMocks
  private BookServiceImpl bookService;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.initMocks(this);
  }

  @Test
  void getById_withValidId_shouldReturnBook() {
    // Arrange
    long bookId = 1L;
    Book book = new Book();
    Mockito.when(bookDao.queryById(Mockito.anyLong())).thenReturn(book);

    // Act
    Book result = bookService.getById(bookId);

    // Assert
    assertEquals(book, result);
    Mockito.verify(bookDao, Mockito.times(1)).queryById(bookId);
  }

  @Test
  void getById_withInvalidId_shouldReturnNull() {
    // Arrange
    long bookId = -1L;
    Mockito.when(bookDao.queryById(Mockito.anyLong())).thenReturn(null);

    // Act
    Book result = bookService.getById(bookId);

    // Assert
    assertNull(result);
    Mockito.verify(bookDao, Mockito.times(1)).queryById(bookId);
  }
}
