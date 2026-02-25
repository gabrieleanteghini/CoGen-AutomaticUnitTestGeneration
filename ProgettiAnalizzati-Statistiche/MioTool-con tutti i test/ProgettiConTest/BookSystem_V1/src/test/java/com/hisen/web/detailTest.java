package com.hisen.web;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;
import org.springframework.ui.Model;

import com.hisen.entity.Book;

public class detailTest {
  
  private BookController bookController;
  
  @Before
  public void setUp() {
    bookController = new BookController();
  }
  
  @Test
  public void testDetail() {
    Long bookId = 1L;
    Model model = new Model();
    String result = bookController.detail(bookId, model);
    assertEquals("detail", result);
    assertEquals(bookId, model.getAttribute("bookId"));
  }

  @Test
  public void testDetail_BookNotFound() {
    Long bookId = 999L; // Assuming there is no book with the ID 999
    Model model = new Model();
    String result = bookController.detail(bookId, model);
    assertNull(model.getAttribute("book"));
    assertEquals("error", result);
  }

  @Test
  public void testDetail_ModelNull() {
    Long bookId = 1L;
    String result = bookController.detail(bookId, null);
    assertNull(result);
  }

  @Test
  public void testDetail_ValidInput() {
    Long bookId = 1L;
    Model model = new Model();
    Book book = new Book();
    book.setId(bookId);
  
    // Mocking the bookService to return the book
    when(bookService.getById(bookId)).thenReturn(book);
  
    String result = bookController.detail(bookId, model);
    assertEquals("detail", result);
    assertEquals(book, model.getAttribute("book"));
  }
}
