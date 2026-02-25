package com.hisen.dao;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class deleteBookByIdTest {
  
  private BookDao bookDao;
  
  @Before
  public void setUp() {
    bookDao = new BookDao();
  }
  
  @Test
  public void testDeleteBookById() {
    long id = 1;
    
    int result = bookDao.deleteBookById(id);
    
    assertEquals(1, result);
  }
  
  @Test
  public void testDeleteNonExistentBook() {
    long id = -1;
    
    int result = bookDao.deleteBookById(id);
    
    assertEquals(0, result);
  }
  
  @Test
  public void testDeleteBookWithNullId() {
    long id = 0;
    
    int result = bookDao.deleteBookById(id);
    
    assertEquals(0, result);
  }
  
  @Test
  public void testDeleteBookWithMultipleInstances() {
    long id = 2;
    
    int result = bookDao.deleteBookById(id);
    
    assertEquals(2, result);
  }
  
}
