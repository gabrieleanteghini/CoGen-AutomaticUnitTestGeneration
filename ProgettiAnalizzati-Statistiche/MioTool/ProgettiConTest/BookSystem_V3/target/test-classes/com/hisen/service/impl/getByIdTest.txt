package com.hisen.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getByIdTest {

  private BookServiceImpl bookService;

  @Before
  public void setUp() {
    bookService = new BookServiceImpl();
  }

  @Test
  public void testGetById() {
    long bookId = 1L;
    Book book = bookService.getById(bookId);
    assertNotNull(book);
    assertEquals(bookId, book.getId());
  }

  @Test
  public void testGetById_InvalidId() {
    long bookId = -1L;
    Book book = bookService.getById(bookId);
    assertNull(book);
  }

  @Test
  public void testGetById_NonexistentId() {
    long bookId = 100L;
    Book book = bookService.getById(bookId);
    assertNull(book);
  }

  @Test
  public void testGetById_NullId() {
    Long bookId = null;
    IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
      bookService.getById(bookId);
    });
    assertEquals("Book id cannot be null", exception.getMessage());
  }

}
