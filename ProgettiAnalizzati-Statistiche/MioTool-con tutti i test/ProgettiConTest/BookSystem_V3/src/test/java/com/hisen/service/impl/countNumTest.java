package com.hisen.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import static org.mockito.Mockito.*;

public class countNumTest {

  private BookServiceImpl bookService;
  
  @Before
  void setUp() {
    bookService = new BookServiceImpl();
    bookService.bookDao = mock(BookDao.class);
  }

  @Test
  void testCountNum() {
    int count = bookService.countNum();
    assertEquals(10, count);
  }
  
  @Test
  void testCountNumWhenNoBooks() {
    // Arrange
    when(bookDao.countNum()).thenReturn(0);
    
    // Act
    int count = bookService.countNum();
    
    // Assert
    assertEquals(0, count);
  }

  @Test
  void testCountNumWhenMultipleBooks() {
    // Arrange
    when(bookDao.countNum()).thenReturn(100);
    
    // Act
    int count = bookService.countNum();
    
    // Assert
    assertEquals(100, count);
  }

  @Test
  void testCountNumWhenNegativeCount() {
    // Arrange
    when(bookDao.countNum()).thenReturn(-10);
    
    // Act
    int count = bookService.countNum();
    
    // Assert
    assertEquals(-10, count);
  }
}
