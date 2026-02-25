package com.hisen.dao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class queryByIdTest {

  private BookDao bookDao;

  @Before
  public void setUp() {
    bookDao = new BookDao();
  }

  @Test
  public void testQueryById() {
    long id = 1;
    Book book = bookDao.queryById(id);
    assertNotNull(book);
    assertEquals(id, book.getBookId());
  }

  @Test
  public void testQueryById_returnsNullForNonExistingId() {
    long id = 999;
    Book book = bookDao.queryById(id);
    assertNull(book);
  }

  @Test
  public void testQueryById_returnsCorrectBookForExistingId() {
    long id = 2;
    Book book = bookDao.queryById(id);
    assertNotNull(book);
    assertEquals(id, book.getBookId());
  }

  @Test
  public void testQueryById_returnsNullForNegativeId() {
    long id = -1;
    Book book = bookDao.queryById(id);
    assertNull(book);
  }

  @Test
  public void testQueryById_returnsCorrectBookForZeroId() {
    long id = 0;
    Book book = bookDao.queryById(id);
    assertNotNull(book);
    assertEquals(id, book.getBookId());
  }
}
