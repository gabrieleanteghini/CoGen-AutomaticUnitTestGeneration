package com.hisen.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Before;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class getByIdTest {
  
  @Mock
  private BookDao bookDao;
  
  @InjectMocks
  private BookServiceImpl bookService;
  
  @Before
  void setUp() {
    MockitoAnnotations.initMocks(this);
  }

  @Test
  void testGetById() {
    // Arrange
    long bookId = 123;
    Book expectedBook = new Book();
    expectedBook.setId(bookId);

    given(bookDao.queryById(bookId)).willReturn(expectedBook);

    // Act
    Book actualBook = bookService.getById(bookId);

    // Assert
    assertEquals(expectedBook, actualBook);
  }
}
