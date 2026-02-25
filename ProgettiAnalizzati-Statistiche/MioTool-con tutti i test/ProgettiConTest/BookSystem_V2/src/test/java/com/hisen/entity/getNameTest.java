package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class getNameTest {
  
  private Book book;
  
  @Before
  public void setUp() {
    book = new Book();
  }
  
  @Test
  public void testGetName() {
    String expected = "Test Book";
    book.setName(expected);
    String actual = book.getName();
    assertEquals(expected, actual);
  }
  
  // Add more test methods here if needed
  
}
