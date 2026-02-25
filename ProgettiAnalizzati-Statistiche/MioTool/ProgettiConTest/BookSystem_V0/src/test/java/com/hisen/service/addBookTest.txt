package com.hisen.service;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;
import com.hisen.service.impl.BookServiceImpl;

public class addBookTest {
  private BookService bookService;

  @Before
  public void setUp() {
    bookService = new BookServiceImpl();
  }

  @Test
  public void testAddBook() {
    // Create a new book
    Book book = new Book();
    book.setName("Sample Book");
    book.setAuthor("Sample Author");

    // Add the book
    int result = bookService.addBook(book);

    // Verify that the book was added
    assertEquals(1, result);
  }
}
