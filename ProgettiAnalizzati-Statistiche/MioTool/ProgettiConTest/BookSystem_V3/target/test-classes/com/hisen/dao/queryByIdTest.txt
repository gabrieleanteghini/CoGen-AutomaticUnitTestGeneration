package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class queryByIdTest {

  private BookDao bookDao;

  @Before
  public void setUp() {
    bookDao = new BookDaoImpl();
  }

  @Test
  public void testQueryById() {
    long id = 1;
    Book book = bookDao.queryById(id);

    assertNotNull(book);
    assertEquals(id, book.getId());
  }

  @Test
  public void testQueryByIdWithInvalidId() {
    long id = -1;
    Book book = bookDao.queryById(id);

    assertNull(book);
  }

  @Test
  public void testQueryByIdWithNonExistingId() {
    long id = 100;
    Book book = bookDao.queryById(id);

    assertNull(book);
  }

  // Add more test methods for the other methods in BookDao if needed

  // ...

  @AfterEach
  public void tearDown() {
    // Clean up resources after each test if necessary
  }
}
