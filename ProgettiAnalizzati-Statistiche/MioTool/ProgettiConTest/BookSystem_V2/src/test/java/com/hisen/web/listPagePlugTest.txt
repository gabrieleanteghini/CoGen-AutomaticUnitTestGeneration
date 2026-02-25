package com.hisen.web;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.springframework.ui.Model;

import java.util.List;

public class listPagePlugTest {
  
  private BookController bookController;
  
  @Before
  public void setUp() {
    bookController = new BookController();
  }
  
  @Test
  public void testListPagePlug() {
    // Arrange
    int start = 1;
    Model model = new Model();
    
    // Act
    String result = bookController.listPagePlug(String.valueOf(start), model);
    
    // Assert
    assertEquals("readingList", result);
    List<Book> books = (List<Book>) model.getAttribute("books");
    assertNotNull(books);
    // Add more assertions as needed
  }

  @Test
  public void testListPagePlug_StartGreaterThanTotalBooks() {
    // Arrange
    int start = 100;
    Model model = new Model();
    
    // Act
    String result = bookController.listPagePlug(String.valueOf(start), model);
    
    // Assert
    assertEquals("readingList", result);
    List<Book> books = (List<Book>) model.getAttribute("books");
    assertNotNull(books);
    assertTrue(books.isEmpty());
    // Add more assertions as needed
  }

  @Test
  public void testListPagePlug_StartLessThanZero() {
    // Arrange
    int start = -10;
    Model model = new Model();
    
    // Act
    String result = bookController.listPagePlug(String.valueOf(start), model);
    
    // Assert
    assertEquals("readingList", result);
    List<Book> books = (List<Book>) model.getAttribute("books");
    assertNotNull(books);
    // Add more assertions as needed
  }
}
