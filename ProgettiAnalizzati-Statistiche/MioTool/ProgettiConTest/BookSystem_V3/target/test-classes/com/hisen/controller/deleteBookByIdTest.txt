package com.hisen.controller;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class deleteBookByIdTest {
  
  private BookController bookController;
  
  @Before
  public void setUp() {
    bookController = new BookController();
  }
  
  @Test
  public void testDeleteBookById_Success() {
    Long bookId = 1L;
    String result = bookController.deleteBookById(bookId);
    assertEquals("success", result);
  }
  
  @Test
  public void testDeleteBookById_Failure() {
    Long bookId = -1L;
    String result = bookController.deleteBookById(bookId);
    assertEquals("error", result);
  }
  
  @Test
  public void testDeleteBookById_NullId() {
    Long bookId = null;
    String result = bookController.deleteBookById(bookId);
    assertEquals("error", result);
  }
  
  @Test
  public void testDeleteBookById_ZeroId() {
    Long bookId = 0L;
    String result = bookController.deleteBookById(bookId);
    assertEquals("error", result);
  }
  
}
