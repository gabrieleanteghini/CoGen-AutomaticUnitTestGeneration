package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class getBookIdTest {
  
  @Test
  public void testGetBookId() {
    Book book = new Book();
    long expectedBookId = 12345;
    book.setBookId(expectedBookId);
    
    long actualBookId = book.getBookId();
    
    assertEquals(expectedBookId, actualBookId);
  }
}
