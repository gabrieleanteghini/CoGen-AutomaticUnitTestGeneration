package com.hisen.bean.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.sql.Date;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.bean.entity.Book;
import com.hisen.bean.entity.AppointmentExample.Criteria;

public class getBookIdTest {
  
  @Test
  public void testGetBookId() {
    // Create a new instance of the Book class
    Book book = new Book();
    
    // Set a value for the bookId property
    long expectedBookId = 12345L;
    book.setBookId(expectedBookId);
    
    // Verify that the getBookId method returns the expected value
    long actualBookId = book.getBookId();
    assertEquals(expectedBookId, actualBookId);
  }
  
}
