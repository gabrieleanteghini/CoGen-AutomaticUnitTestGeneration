package com.hisen.dao;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class updateBookTest {

  private BookDao bookDao;

  @Before
  public void setUp() {
    // Initialize the bookDao object
    bookDao = new BookDaoImpl();
  }

  @Test
  public void testUpdateBook() {
    // Create a new book object for testing
    Book book = new Book();
    book.setId(1);
    book.setTitle("New Title");
    book.setAuthor("New Author");
    book.setPrice(19.99);

    // Call the updateBook() method
    int result = bookDao.updateBook(book);

    // Check if the update was successful
    assertEquals(1, result);

    // Verify the updated book details
    Book updatedBook = bookDao.queryById(1);
    assertNotNull(updatedBook);
    assertEquals("New Title", updatedBook.getTitle());
    assertEquals("New Author", updatedBook.getAuthor());
    assertEquals(19.99, updatedBook.getPrice(), 0.01);
  }

  @Test
  public void testUpdateBookNegativeId() {
    // Create a new book object for testing
    Book book = new Book();
    book.setId(-1);
    book.setTitle("New Title");
    book.setAuthor("New Author");
    book.setPrice(19.99);

    // Call the updateBook() method
    int result = bookDao.updateBook(book);

    // Check if the update was unsuccessful
    assertEquals(0, result);
  }

  @Test
  public void testUpdateBookNullTitle() {
    // Create a new book object for testing
    Book book = new Book();
    book.setId(1);
    book.setAuthor("New Author");
    book.setPrice(19.99);

    // Call the updateBook() method
    int result = bookDao.updateBook(book);

    // Check if the update was unsuccessful
    assertEquals(0, result);
  }

  @Test
  public void testUpdateBookNullAuthor() {
    // Create a new book object for testing
    Book book = new Book();
    book.setId(1);
    book.setTitle("New Title");
    book.setPrice(19.99);

    // Call the updateBook() method
    int result = bookDao.updateBook(book);

    // Check if the update was unsuccessful
    assertEquals(0, result);
  }

  @Test
  public void testUpdateBookZeroPrice() {
    // Create a new book object for testing
    Book book = new Book();
    book.setId(1);
    book.setTitle("New Title");
    book.setAuthor("New Author");
    book.setPrice(0);

    // Call the updateBook() method
    int result = bookDao.updateBook(book);

    // Check if the update was unsuccessful
    assertEquals(0, result);
  }

  @Test
  public void testUpdateBookNonexistentBook() {
    // Create a new book object for testing
    Book book = new Book();
    book.setId(100);
    book.setTitle("New Title");
    book.setAuthor("New Author");
    book.setPrice(19.99);

    // Call the updateBook() method
    int result = bookDao.updateBook(book);

    // Check if the update was unsuccessful
    assertEquals(0, result);
  }
}
