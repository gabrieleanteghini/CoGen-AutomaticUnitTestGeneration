package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class countNumTest {
  
  private BookDao bookDao;
  
  @BeforeEach
  public void setUp() {
    bookDao = new BookDaoImpl();
  }
  
  @Test
  public void testCountNum() {
    int count = bookDao.countNum();
    assertEquals(10, count);
  }
  
  @Test
  public void testCountNumWhenNoBooksExist() {
    removeAllBooks();

    int count = bookDao.countNum();
    assertEquals(0, count);
  }

  @Test
  public void testCountNumWhenOneBookExists() {
    Book book = new Book();
    book.setId(1);
    book.setTitle("Book 1");
    addBook(book);

    int count = bookDao.countNum();
    assertEquals(1, count);
  }

  @Test
  public void testCountNumWhenMultipleBooksExist() {
    for (int i = 1; i <= 5; i++) {
      Book book = new Book();
      book.setId(i);
      book.setTitle("Book " + i);
      addBook(book);
    }

    int count = bookDao.countNum();
    assertEquals(5, count);
  }
  
  // Helper methods
  private void removeAllBooks() {
    // ...
  }

  private void addBook(Book book) {
    // ...
  }
}
